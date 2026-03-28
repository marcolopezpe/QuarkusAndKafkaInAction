const RESULTS_API = "http://localhost:8003/api/results/votes/VOTACION-2026-1/totals";

async function loadResults() {
    const response = await fetch(RESULTS_API);
    const data = await response.json();

    const tbody = document.querySelector("#resultsTable tbody");
    tbody.innerHTML = "";

    data.forEach(item => {
        tbody.innerHTML += `
            <tr>
                <td>${item.optionId}</td>
                <td>${item.total}</td>
            </tr>
        `;
    });
}

loadResults();
setInterval(loadResults, 5000);