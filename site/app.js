const questions = [
  { category: "syntax", prompt: "Choose the correct sentence.", options: ["She don't like tea.", "She doesn't like tea.", "She not likes tea.", "She isn't like tea."], answer: 1, explanation: "Use doesn't + the base form of the verb with she, he, or it." },
  { category: "syntax", prompt: "Which sentence uses the present perfect?", options: ["I went yesterday.", "I go every day.", "I have visited Bali.", "I am going tomorrow."], answer: 2, explanation: "The present perfect uses have or has + a past participle." },
  { category: "syntax", prompt: "Choose the correct passive form.", options: ["The report writes.", "The report was written.", "The report is writing.", "The report wrote."], answer: 1, explanation: "The past simple passive uses was or were + a past participle." },
  { category: "syntax", prompt: "Which sentence has correct subject-verb agreement?", options: ["The list of items are on the desk.", "The list of items is on the desk.", "The lists of item is on the desk.", "Items list are."], answer: 1, explanation: "The subject is list, which is singular, so use is." },
  { category: "syntax", prompt: "Choose the correct indirect question.", options: ["Tell me where is the station.", "Tell me where the station is.", "Tell me where does the station is.", "Tell me the station where is."], answer: 1, explanation: "Indirect questions use statement word order: subject before verb." },
  { category: "syntax", prompt: "Which sentence is in the past perfect?", options: ["They left before I arrived.", "They had left before I arrived.", "They have left before I arrived.", "They leave before I arrived."], answer: 1, explanation: "The past perfect uses had + a past participle." },
  { category: "lexical", prompt: "What does 'scarce' mean?", options: ["Very common", "In short supply", "Extremely expensive", "Easy to find"], answer: 1, explanation: "Scarce means limited in amount or not easy to find." },
  { category: "lexical", prompt: "Choose the closest synonym for 'reluctant'.", options: ["Unwilling", "Angry", "Accurate", "Certain"], answer: 0, explanation: "Reluctant means unwilling or hesitant to do something." },
  { category: "lexical", prompt: "Choose the opposite of 'abundant'.", options: ["Plentiful", "Scarce", "Generous", "Large"], answer: 1, explanation: "Abundant means plentiful; scarce is its opposite." },
  { category: "lexical", prompt: "What does 'meticulous' describe?", options: ["Very careful and precise", "Very fast", "Very noisy", "Very generous"], answer: 0, explanation: "A meticulous person pays close attention to detail." },
  { category: "lexical", prompt: "Choose the correct collocation.", options: ["Make a decision", "Do a decision", "Have a decision", "Take a decision"], answer: 0, explanation: "In standard English, the common collocation is make a decision." },
  { category: "lexical", prompt: "Which word means 'able to recover quickly'?", options: ["Resilient", "Rigid", "Remote", "Fragile"], answer: 0, explanation: "Resilient means able to recover quickly after difficulty." }
];

const byId = (id) => document.getElementById(id);
const storageKeys = { name: "english-skill-lab-name", history: "english-skill-lab-history" };
let activeQuestions = [];
let currentIndex = 0;
let selectedAnswer = null;
let score = 0;
let startedAt = 0;
let answered = false;
let timerId;

byId("learner-name").value = localStorage.getItem(storageKeys.name) || "";
byId("learner-name").addEventListener("change", (event) => {
  localStorage.setItem(storageKeys.name, event.target.value.trim());
});

function readHistory() {
  try {
    const saved = JSON.parse(localStorage.getItem(storageKeys.history) || "[]");
    return Array.isArray(saved) ? saved : [];
  } catch {
    return [];
  }
}

function updateQuestionCounts() {
  const category = byId("category").value;
  const available = questions.filter((question) => category === "all" || question.category === category).length;
  const countSelect = byId("question-count");
  const previousValue = countSelect.value;
  const choices = [{ value: "5", label: "5 questions" }];
  if (available >= 10) choices.push({ value: "10", label: "10 questions" });
  choices.push({ value: "all", label: `All ${available} available` });
  countSelect.replaceChildren();
  choices.forEach(({ value, label }) => {
    const option = document.createElement("option");
    option.value = value;
    option.textContent = label;
    countSelect.append(option);
  });
  countSelect.value = choices.some((choice) => choice.value === previousValue)
    ? previousValue
    : "all";
}

function renderHistory() {
  const history = readHistory();
  byId("empty-history").classList.toggle("hidden", history.length > 0);
  const list = byId("history-list");
  list.replaceChildren();
  history.slice(0, 5).forEach((record) => {
    const item = document.createElement("li");
    const details = document.createElement("span");
    details.textContent = `${record.category} · ${record.date}`;
    const result = document.createElement("strong");
    result.textContent = `${record.score}/${record.total} (${record.percentage}%)`;
    item.append(details, result);
    list.append(item);
  });
}

function startPractice() {
  const category = byId("category").value;
  const selected = questions.filter((question) => category === "all" || question.category === category);
  activeQuestions = selected.sort(() => Math.random() - 0.5);
  const requestedCount = byId("question-count").value;
  if (requestedCount !== "all") activeQuestions = activeQuestions.slice(0, Number(requestedCount));
  currentIndex = 0;
  score = 0;
  startedAt = Date.now();
  window.clearInterval(timerId);
  timerId = window.setInterval(updateTimer, 1000);
  updateTimer();
  byId("result").classList.add("hidden");
  byId("quiz").classList.remove("hidden");
  renderQuestion();
  byId("quiz").scrollIntoView({ behavior: "smooth", block: "start" });
}

function updateTimer() {
  byId("timer").textContent = `${Math.floor((Date.now() - startedAt) / 1000)} sec`;
}

function renderQuestion() {
  const question = activeQuestions[currentIndex];
  selectedAnswer = null;
  answered = false;
  byId("progress").textContent = `Question ${currentIndex + 1} of ${activeQuestions.length}`;
  updateTimer();
  byId("progress-bar").style.width = `${((currentIndex + 1) / activeQuestions.length) * 100}%`;
  byId("question-category").textContent = question.category === "syntax" ? "Syntactic knowledge" : "Lexical knowledge";
  byId("question-prompt").textContent = question.prompt;
  byId("feedback").textContent = "";
  byId("quiz-action").textContent = "Check answer";
  byId("quiz-action").disabled = true;
  const options = byId("options");
  options.replaceChildren();
  question.options.forEach((option, index) => {
    const button = document.createElement("button");
    button.type = "button";
    button.className = "option";
    button.textContent = `${String.fromCharCode(65 + index)}. ${option}`;
    button.addEventListener("click", () => {
      if (answered) return;
      selectedAnswer = index;
      options.querySelectorAll(".option").forEach((element) => element.classList.remove("selected"));
      button.classList.add("selected");
      byId("quiz-action").disabled = false;
    });
    options.append(button);
  });
}

function checkOrContinue() {
  const question = activeQuestions[currentIndex];
  if (!answered) {
    answered = true;
    const correct = selectedAnswer === question.answer;
    if (correct) score += 1;
    byId("options").querySelectorAll(".option").forEach((option, index) => {
      if (index === question.answer) option.classList.add("correct");
      else if (index === selectedAnswer) option.classList.add("incorrect");
    });
    byId("feedback").textContent = `${correct ? "Correct!" : "Not quite."} ${question.explanation}`;
    byId("quiz-action").textContent = currentIndex === activeQuestions.length - 1 ? "See results" : "Next question";
    return;
  }
  if (currentIndex < activeQuestions.length - 1) {
    currentIndex += 1;
    renderQuestion();
  } else {
    finishPractice();
  }
}

function finishPractice() {
  window.clearInterval(timerId);
  const total = activeQuestions.length;
  const percentage = Math.round((score / total) * 100);
  const category = byId("category").selectedOptions[0].textContent;
  const record = {
    category,
    date: new Date().toLocaleDateString(),
    score,
    total,
    percentage
  };
  const history = [record, ...readHistory()].slice(0, 20);
  localStorage.setItem(storageKeys.history, JSON.stringify(history));
  byId("quiz").classList.add("hidden");
  byId("result-title").textContent = `${percentage}% · ${score} / ${total}`;
  byId("result-summary").textContent = percentage >= 80
    ? "Excellent work. Keep building on what you know."
    : percentage >= 60
      ? "Good progress. Review the references and try again."
      : "Keep practicing. Every attempt helps you improve.";
  byId("result").classList.remove("hidden");
  renderHistory();
  byId("result").scrollIntoView({ behavior: "smooth", block: "center" });
}

byId("category").addEventListener("change", updateQuestionCounts);
byId("start-button").addEventListener("click", startPractice);
byId("quiz-action").addEventListener("click", checkOrContinue);
byId("cancel-button").addEventListener("click", () => {
  window.clearInterval(timerId);
  byId("quiz").classList.add("hidden");
});
byId("again-button").addEventListener("click", () => {
  byId("result").classList.add("hidden");
  byId("practice-panel").scrollIntoView({ behavior: "smooth", block: "start" });
});
byId("clear-history").addEventListener("click", () => {
  localStorage.removeItem(storageKeys.history);
  renderHistory();
  updateQuestionCounts();
});
renderHistory();
