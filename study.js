"use strict";

const chapters = window.STUDY;
const guides = window.STUDY_GUIDES;
const $ = (id) => document.getElementById(id);
const query = $("query");
const files = $("files");
const examples = $("examples");
const positions = new Map();
let chapterIndex = 0;
let visible = [];

const chapterButtons = chapters.map((chapter, index) => {
  const button = document.createElement("button");
  button.className = "chapter";
  button.textContent = chapter.id.slice(0, 2) + " " + chapter.title;
  button.addEventListener("click", () => openChapter(index));
  $("chapters").append(button);
  return button;
});

function renderList(id, entries) {
  $(id).replaceChildren(...entries.map((entry) => {
    const li = document.createElement("li");
    li.textContent = entry;
    return li;
  }));
}

function showFile() {
  const index = files.selectedIndex;
  const item = visible[index];
  $("position").textContent = item ? `${index + 1} / ${visible.length}` : "검색 결과 없음";
  $("prev").disabled = index <= 0;
  $("next").disabled = index < 0 || index >= visible.length - 1;
  $("file-title").textContent = item?.path.split("/").at(-1) ?? "";
  $("origin").textContent = item ? "원본 위치 · " + item.source : "";
  $("redacted").hidden = !item?.redacted;
  $("code").textContent = item?.code ?? "";
  $("code-heading").hidden = !item;
  const annotations = guides[chapters[chapterIndex].id].annotations[item?.path] ?? [];
  $("file-notes").hidden = !annotations.length;
  renderList("annotation-list", annotations.map(({line, text}) =>
    line ? `${line}행 · ${text}` : text
  ));
  examples.selectedIndex = annotations.length
    ? chapterExamplePaths().indexOf(item.path) + 1
    : 0;
  $("preview").scrollTop = 0;
  $("preview").hidden = !item;
  $("file-link").hidden = !item;
  if (item) {
    positions.set(chapterIndex, item.path);
    $("file-link").href = item.path.split("/").map(encodeURIComponent).join("/");
    $("file-link").download = item.path.split("/").at(-1);
    $("file-link").textContent = "파일 사본 다운로드";
  }
}

function refreshFiles() {
  const chapter = chapters[chapterIndex];
  const terms = query.value.trim().toLowerCase().split(/\s+/).filter(Boolean);
  const selected = positions.get(chapterIndex);
  visible = chapter.files.filter((item) => {
    if (!terms.length) return true;
    const content = (item.path + " " + item.source + " " + item.code).toLowerCase();
    return terms.every((term) => content.includes(term));
  });
  files.replaceChildren(...visible.map((item) => new Option(item.path.split("/").slice(2).join(" / "), item.path)));
  if (visible.some((item) => item.path === selected)) files.value = selected;
  showFile();
}

function chapterExamplePaths() {
  return Object.keys(guides[chapters[chapterIndex].id].annotations);
}

function openChapter(index) {
  chapterIndex = index;
  const chapter = chapters[index];
  query.value = "";
  renderList("chapter-details", guides[chapter.id].details);
  examples.replaceChildren(
    new Option("대표 예제를 선택하세요", ""),
    ...chapterExamplePaths().map((path) => new Option(path.split("/").at(-1), path))
  );
  $("title").textContent = chapter.id.slice(0, 2) + " " + chapter.title;
  $("guide").textContent = chapter.guide;
  $("exercise").textContent = "실습 · " + chapter.exercise;
  $("next-chapter").disabled = index === chapters.length - 1;
  chapterButtons.forEach((button, i) => {
    if (i === index) button.setAttribute("aria-current", "step");
    else button.removeAttribute("aria-current");
  });
  refreshFiles();
}

query.addEventListener("input", refreshFiles);
files.addEventListener("change", showFile);
examples.addEventListener("change", () => {
  const path = examples.value;
  if (!path) return;
  positions.set(chapterIndex, path);
  query.value = "";
  refreshFiles();
});
$("prev").addEventListener("click", () => { files.selectedIndex--; showFile(); });
$("next").addEventListener("click", () => { files.selectedIndex++; showFile(); });
$("next-chapter").addEventListener("click", () => openChapter(chapterIndex + 1));
openChapter(0);
