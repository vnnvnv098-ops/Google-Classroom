
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Add Quiz Questions</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/resources/css/common.css">
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/resources/css/public.css">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

    <style>
        body {
            background: #f8f9fa;
        }

        .quiz-container {
            padding: 25px;
        }

        .quiz-page {
            max-width: 900px;
            margin: 10px auto;
        }

        .quiz-header,
        .question-card {
            background: #fff;
            border: 1px solid #dadce0;
            border-radius: 12px;
            padding: 24px;
            margin-bottom: 20px;
        }

        .quiz-header h4 {
            font-weight: 600;
            margin-bottom: 8px;
        }

        .question-card {
            position: relative;
        }

        .question-number {
            font-weight: 600;
            font-size: 16px;
        }

        .question-input {
            border: none;
            border-bottom: 1px solid #ced4da;
            border-radius: 0;
            padding-left: 0;
        }

        .question-input:focus {
            box-shadow: none;
            border-bottom: 2px solid #0d6efd;
        }

        .option-row {
            display: flex;
            align-items: center;
            gap: 10px;
            margin-bottom: 12px;
        }

        .option-row input[type="text"] {
            flex: 1;
        }

        .question-actions {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-top: 20px;
        }

        .add-question-btn {
            border: 1px dashed #0d6efd;
            background: #fff;
            color: #0d6efd;
            padding: 12px 20px;
            border-radius: 8px;
        }

        .add-question-btn:hover {
            background: #eef5ff;
        }

        .remove-question {
            color: #dc3545;
        }

        .bottom-actions {
            display: flex;
            justify-content: flex-end;
            gap: 10px;
            margin-top: 25px;
        }

        .points-input {
            max-width: 100px;
        }

        @media (max-width: 768px) {
            .quiz-container {
                padding: 12px;
            }

            .quiz-header,
            .question-card {
                padding: 18px;
            }
        }
    </style>
</head>

<body class="dashboard-body">

    <jsp:include page="/WEB-INF/views/fragment/dashboard-header.jsp" />

    <div class="dashboard-layout">

        <jsp:include page="/WEB-INF/views/fragment/dashboard-sidebar.jsp" />

        <main class="dashboard-main">

            <jsp:include page="/WEB-INF/views/fragment/teacher-classroom-header.jsp">
                <jsp:param name="activeTab" value="classwork"/>
            </jsp:include>

            <div class="quiz-container">

                <div class="quiz-page">

                    <!-- Quiz Information -->
                    <div class="quiz-header">

                        <h4>
                            <c:out value="${quiz.title}"/>
                        </h4>

                        <p class="text-muted mb-1">
                            <c:out value="${quiz.instructions}"/>
                        </p>

                        <div class="text-muted small mt-3">
                            <i class="bi bi-question-circle me-1"></i>

                            <c:choose>
                                <c:when test="${isEditMode}">
                                    Edit questions and answers
                                </c:when>
                                <c:otherwise>
                                    Add questions to your quiz
                                </c:otherwise>
                            </c:choose>
                        </div>

                    </div>

                    <!-- Questions Form -->
                    <form id="questionsForm"
                          action="${pageContext.request.contextPath}/quiz/questions/save"
                          method="post">

                        <input type="hidden"
                               name="quizId"
                               value="${quiz.quizId}">

                        <input type="hidden"
                               name="classroomId"
                               value="${quiz.classroomId}">

                        <div id="questionsContainer">

                            <!-- Existing Questions -->
                            <c:forEach items="${questions}" var="question">

                                <div class="question-card">

                                    <input type="hidden"
                                           class="question-id"
                                           value="${question.quizQuestionId}">

                                    <div class="d-flex justify-content-between align-items-center mb-4">

                                        <span class="question-number fw-semibold"></span>

                                        <button type="button"
                                                class="btn btn-sm remove-question"
                                                onclick="removeQuestion(this)">
                                            <i class="bi bi-trash"></i>
                                            Remove
                                        </button>

                                    </div>

                                    <div class="mb-4">

                                        <label class="form-label fw-semibold">
                                            Question
                                        </label>

                                        <textarea class="form-control question-input question-text"
                                                  rows="2"
                                                  placeholder="Enter your question"
                                                  required><c:out value="${question.questionText}"/></textarea>

                                    </div>

                                    <div class="row mb-4">

                                        <div class="col-md-8 mb-3 mb-md-0">

                                            <label class="form-label fw-semibold">
                                                Question Type
                                            </label>

                                            <select class="form-select question-type"
                                                    onchange="changeQuestionType(this)"
                                                    required>

                                                <option value="MULTIPLE_CHOICE"
                                                    ${question.questionType == 'MULTIPLE_CHOICE' ? 'selected' : ''}>
                                                    Multiple Choice
                                                </option>

                                                <option value="TRUE_FALSE"
                                                    ${question.questionType == 'TRUE_FALSE' ? 'selected' : ''}>
                                                    True / False
                                                </option>

                                                <option value="SHORT_ANSWER"
                                                    ${question.questionType == 'SHORT_ANSWER' ? 'selected' : ''}>
                                                    Short Answer
                                                </option>

                                            </select>

                                        </div>

                                        <div class="col-md-4">

                                            <label class="form-label fw-semibold">
                                                Points
                                            </label>

                                            <input type="number"
                                                   class="form-control points-input question-points"
                                                   value="${question.points}"
                                                   min="1"
                                                   required>

                                        </div>

                                    </div>

                                    <div class="options-section"
                                         style="${question.questionType == 'SHORT_ANSWER' ? 'display:none;' : ''}">

                                        <label class="form-label fw-semibold">
                                            Answer Options
                                        </label>

                                        <div class="options-container">

                                            <c:forEach items="${optionsMap[question.quizQuestionId]}"
                                                       var="option">

                                                <div class="option-row">

                                                    <input type="hidden"
                                                           class="option-id"
                                                           value="${option.quizOptionId}">

                                                    <input type="radio"
                                                           class="correct-option"
                                                          <c:if test="${option.correct}">checked</c:if>>

                                                    <input type="text"
                                                           class="form-control option-text"
                                                           placeholder="Enter answer option"
                                                           value="<c:out value='${option.optionText}'/>"
                                                           required>

                                                    <button type="button"
                                                            class="btn btn-sm text-danger"
                                                            onclick="removeOption(this)">
                                                        <i class="bi bi-x-lg"></i>
                                                    </button>

                                                </div>

                                            </c:forEach>

                                        </div>

                                        <button type="button"
                                                class="btn btn-sm btn-outline-primary mt-2"
                                                onclick="addOption(this)"
                                                style="${question.questionType == 'TRUE_FALSE' ? 'display:none;' : ''}">

                                            <i class="bi bi-plus-circle me-1"></i>
                                            Add Option

                                        </button>

                                        <small class="d-block text-muted mt-2">
                                            Select the radio button beside the correct answer.
                                        </small>

                                    </div>

                                </div>

                            </c:forEach>

                        </div>

                        <button type="button"
                                class="add-question-btn"
                                onclick="addQuestion()">

                            <i class="bi bi-plus-circle me-2"></i>
                            Add Question

                        </button>

                        <div class="bottom-actions">

                            <a href="${pageContext.request.contextPath}/classroom/${quiz.classroomId}/classwork"
                               class="btn btn-outline-secondary">
                                Cancel
                            </a>

                            <button type="submit"
                                    class="btn btn-primary">

                                <i class="bi bi-check-lg me-1"></i>
                                Save Questions

                            </button>

                        </div>

                    </form>

                </div>

            </div>

        </main>

    </div>

<script>

function addQuestion() {

    const container = document.getElementById("questionsContainer");

    const card = document.createElement("div");

    card.className = "question-card";

    card.innerHTML = `
        <input type="hidden" class="question-id" value="">

        <div class="d-flex justify-content-between align-items-center mb-4">

            <span class="question-number fw-semibold"></span>

            <button type="button"
                    class="btn btn-sm remove-question"
                    onclick="removeQuestion(this)">

                <i class="bi bi-trash"></i>
                Remove

            </button>

        </div>

        <div class="mb-4">

            <label class="form-label fw-semibold">
                Question
            </label>

            <textarea class="form-control question-input question-text"
                      rows="2"
                      placeholder="Enter your question"
                      required></textarea>

        </div>

        <div class="row mb-4">

            <div class="col-md-8 mb-3 mb-md-0">

                <label class="form-label fw-semibold">
                    Question Type
                </label>

                <select class="form-select question-type"
                        onchange="changeQuestionType(this)"
                        required>

                    <option value="MULTIPLE_CHOICE">Multiple Choice</option>
                    <option value="TRUE_FALSE">True / False</option>
                    <option value="SHORT_ANSWER">Short Answer</option>

                </select>

            </div>

            <div class="col-md-4">

                <label class="form-label fw-semibold">
                    Points
                </label>

                <input type="number"
                       class="form-control points-input question-points"
                       value="1"
                       min="1"
                       required>

            </div>

        </div>

        <div class="options-section">

            <label class="form-label fw-semibold">
                Answer Options
            </label>

            <div class="options-container"></div>

            <button type="button"
                    class="btn btn-sm btn-outline-primary mt-2"
                    onclick="addOption(this)">

                <i class="bi bi-plus-circle me-1"></i>
                Add Option

            </button>

            <small class="d-block text-muted mt-2">
                Select the radio button beside the correct answer.
            </small>

        </div>
    `;

    container.appendChild(card);

    changeQuestionType(card.querySelector(".question-type"));

    reindexQuestions();
}


function addOption(button, optionText = "", isCorrect = false, readOnly = false) {

    const card = button.closest(".question-card");
    const optionsContainer = card.querySelector(".options-container");

    const row = document.createElement("div");
    row.className = "option-row";

    row.innerHTML = `
        <input type="hidden" class="option-id" value="">

        <input type="radio"
               class="correct-option">

        <input type="text"
               class="form-control option-text"
               placeholder="Enter answer option"
               required>

        <button type="button"
                class="btn btn-sm text-danger"
                onclick="removeOption(this)">
            <i class="bi bi-x-lg"></i>
        </button>
    `;

    const radio = row.querySelector(".correct-option");
    const text = row.querySelector(".option-text");

    radio.checked = isCorrect;
    text.value = optionText;
    text.readOnly = readOnly;

    optionsContainer.appendChild(row);

    reindexQuestions();
}

function removeOption(button) {

    button.closest(".option-row").remove();

    reindexQuestions();
}


function changeQuestionType(select) {

    const card = select.closest(".question-card");
    const section = card.querySelector(".options-section");
    const optionsContainer = card.querySelector(".options-container");
    const addButton = section.querySelector("button");

    const type = select.value;

    // Short Answer
    if (type === "SHORT_ANSWER") {

        section.style.display = "none";

        reindexQuestions();
        return;
    }

    section.style.display = "block";

    // True / False
    if (type === "TRUE_FALSE") {

        optionsContainer.innerHTML = "";

        addButton.style.display = "none";

        addOption(addButton, "True", true, true);
        addOption(addButton, "False", false, true);

    }

    // Multiple Choice
    else if (type === "MULTIPLE_CHOICE") {

        optionsContainer.innerHTML = "";

        addButton.style.display = "inline-block";

        for (let i = 0; i < 4; i++) {
            addOption(addButton);
        }
    }

    reindexQuestions();
}

function removeQuestion(button) {

    button.closest(".question-card").remove();

    reindexQuestions();
}


// Re-index Question and Option fields before submitting.
function reindexQuestions() {

    const cards = document.querySelectorAll(".question-card");

    cards.forEach((card, questionIndex) => {

        card.dataset.index = questionIndex;

        card.querySelector(".question-number").textContent =
            "Question " + (questionIndex + 1);

        const questionId = card.querySelector(".question-id");

        questionId.name =
            `questions[\${questionIndex}].quizQuestionId`;

        card.querySelector(".question-text").name =
            `questions[\${questionIndex}].questionText`;

        card.querySelector(".question-type").name =
            `questions[\${questionIndex}].questionType`;

        card.querySelector(".question-points").name =
            `questions[\${questionIndex}].points`;

        const optionRows = card.querySelectorAll(".option-row");

        optionRows.forEach((row, optionIndex) => {

            const optionId = row.querySelector(".option-id");

            const radio = row.querySelector(".correct-option");

            const text = row.querySelector(".option-text");

            optionId.name =
                `questions[\${questionIndex}].options[\${optionIndex}].quizOptionId`;

            radio.name =
                `questions[\${questionIndex}].correctOptionIndex`;

            radio.value = optionIndex;

            text.name =
                `questions[\${questionIndex}].options[\${optionIndex}].optionText`;

        });

    });

}


// Form Submit Validation
document.getElementById("questionsForm").addEventListener(
    "submit",
    function(event) {

        reindexQuestions();

        const cards = document.querySelectorAll(".question-card");

        if (cards.length === 0) {

            event.preventDefault();

            alert("Please add at least one question.");

            return;
        }

        for (const card of cards) {

            const type = card.querySelector(".question-type").value;

            if (type === "MULTIPLE_CHOICE"
                    || type === "TRUE_FALSE") {

                const optionRows = card.querySelectorAll(".option-row");

                if (type === "MULTIPLE_CHOICE" && optionRows.length < 2) {

                    event.preventDefault();

                    alert("Multiple Choice questions need at least two options.");

                    return;
                }

                if (type === "TRUE_FALSE" && optionRows.length !== 2) {

                    event.preventDefault();

                    alert("True / False questions must have exactly two options.");

                    return;
                }

                const selected = card.querySelector(
                    ".correct-option:checked"
                );

                if (!selected) {

                    event.preventDefault();

                    alert("Please select the correct answer for each question.");

                    return;
                }

            }

        }

    }
);


// Initialize existing questions without clearing their options.
document.addEventListener("DOMContentLoaded", function() {

    const cards = document.querySelectorAll(".question-card");

    if (cards.length === 0) {

        addQuestion();

    } else {

        cards.forEach(card => {

            const type = card.querySelector(".question-type").value;

            const section = card.querySelector(".options-section");

            const addButton = section.querySelector("button");

            if (type === "SHORT_ANSWER") {

                section.style.display = "none";

            } else {

                section.style.display = "block";

                addButton.style.display =
                    type === "TRUE_FALSE" ? "none" : "inline-block";

            }

        });

        reindexQuestions();

    }

});

</script>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
