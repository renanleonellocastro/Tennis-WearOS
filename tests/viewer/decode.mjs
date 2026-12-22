// Reads a share link of the watch with the web viewer's own code (viewer/js/report of the Tennis repository).
// It prints the JSON text inside the link, the text the viewer writes for the same report, whether the two
// links are equal byte for byte, and what the viewer's report shows.
// Usage: node decode.mjs <viewer checkout> <fragment>
import { pathToFileURL } from 'node:url';

const [checkout, fragment] = process.argv.slice(2);
const load = (path) => import(pathToFileURL(`${checkout}/viewer/js/${path}`).href);
const { decodeShare, encodeShare, FRAGMENT_PREFIX } = await load('report/share.js');
const { buildReport } = await load('report/model.js');

async function inflatedText(link) {
  const base64 = link.slice(FRAGMENT_PREFIX.length).replaceAll('-', '+').replaceAll('_', '/');
  const bytes = Uint8Array.from(atob(base64), (character) => character.charCodeAt(0));
  const stream = new Blob([bytes]).stream().pipeThrough(new DecompressionStream('deflate-raw'));
  return new TextDecoder().decode(await new Response(stream).arrayBuffer());
}

const watchText = await inflatedText(fragment);
const shared = await decodeShare(fragment);
const viewerLink = await encodeShare(shared.snapshot, shared.names, JSON.parse(watchText).lang);
const report = buildReport(shared.snapshot);
console.log(JSON.stringify({
  watchText,
  viewerText: await inflatedText(viewerLink),
  isSameLink: viewerLink === fragment,
  kind: report.kind,
  score: report.score?.text ?? null,
  winner: report.score?.winner ?? null,
  points: report.points?.length ?? null,
  blocks: report.blocks?.length ?? null,
  trackPoints: report.track.length,
  heartPoints: report.heart.length,
}));
