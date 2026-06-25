const listContainer = document.getElementById("list-container");
const inputBox = document.getElementById("input-box");

function addTask() {
    const taskText = inputBox.value.trim();

    if (taskText === '') {
        alert("Você precisa nomear a tarefa!");
        return;
    }

    const li = document.createElement("li");

    li.innerHTML = `
        <div>
            <svg class="svg-checked" xmlns="http://www.w3.org/2000/svg" width="24" height="24" fill="currentColor" viewBox="0 0 24 24">
                <path d="M17 5H7c-1.1 0-2 .9-2 2v10c0 1.1.9 2 2 2h10c1.1 0 2-.9 2-2V7c0-1.1-.9-2-2-2M7 17V7h10v10z"></path>
                <path d="m11 12.59-1.29-1.3-1.42 1.42 2.71 2.7 4.71-4.7-1.42-1.42z"></path>
            </svg>

            <svg class="svg-unchecked" xmlns="http://www.w3.org/2000/svg" width="24" height="24" fill="currentColor" viewBox="0 0 24 24">
                <path d="M19 7c0-1.1-.9-2-2-2H7c-1.1 0-2 .9-2 2v10c0 1.1.9 2 2 2h10c1.1 0 2-.9 2-2zM7 17V7h10v10z"></path>
            </svg>

            ${taskText}
        </div>

        <div class="fechar">
            <svg xmlns="http://www.w3.org/2000/svg" width="20" height="20" fill="currentColor" viewBox="0 0 24 24">
                <path d="m7.76 14.83-2.83 2.83 1.41 1.41 2.83-2.83 2.12-2.12.71-.71.71.71 1.41 1.42 3.54 3.53 1.41-1.41-3.53-3.54-1.42-1.41-.71-.71 5.66-5.66-1.41-1.41L12 10.59 6.34 4.93 4.93 6.34 10.59 12l-.71.71z"></path>
            </svg>
        </div>
    `;

    listContainer.appendChild(li);
    inputBox.value = "";
}

listContainer.addEventListener("click", function(e) {

    const closeButton = e.target.closest(".fechar");

    if (closeButton) {
        closeButton.closest("li").remove();
        return;
    }

    const li = e.target.closest("li");

    if (li) {
        li.classList.toggle("checked");
    }
});
/*
inputBox.addEventListener("keydown", function(e) {
    if (e.key === "Enter") {
        addTask();
    }
});*/