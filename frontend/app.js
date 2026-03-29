const POLL_ID = "VOTACION-2026-1";
const VOTE_API = "http://localhost:8002/api/votes";
const STATUS_API = "http://localhost:8000/api/results/votes";

let voterId = "";
let email = "";
let voteId = "";

function show(id) {
    document.querySelectorAll(".card").forEach(c => c.classList.remove("active"));
    document.getElementById(id).classList.add("active");
}

async function goToVote() {
    voterId = document.getElementById("dni").value;
    email = document.getElementById("email").value;

    if (!voterId || !email) {
        alert("Ingrese DNI y correo");
        return;
    }

    try {
        const response = await fetch(
            `${STATUS_API}/validate?voterId=${encodeURIComponent(voterId)}&pollId=${encodeURIComponent(POLL_ID)}`
        );

        if (!response.ok) {
            throw new Error("Error consultando validación");
        }

        const data = await response.json();

        console.log("Validación:", data);

        // Si ya votó
        if (data.status === 'Already voted') {
            show("alreadyVoted");
            return;
        }

        // Continúa al paso 2
        document.getElementById("dniPreview").innerText = voterId;
        document.getElementById("emailPreview").innerText = email;

        show("step2");

    } catch (error) {
        console.error("Error validando voto:", error);
        show("error");
    }
}

async function submitVote() {
    const optionId = document.getElementById("optionId").value;

    if (!optionId) {
        alert("Seleccione una opción");
        return;
    }

    show("step3");

    const payload = {
        voterId,
        email,
        pollId: POLL_ID,
        optionId
    };

    try {
        const response = await fetch(VOTE_API, {
            method: "POST",
            headers: {"Content-Type": "application/json"},
            body: JSON.stringify(payload)
        });

        const data = await response.json();
        voteId = data.voteId;

        waitForConfirmation();

    } catch (e) {
        show("error");
    }
}

async function waitForConfirmation() {
    const maxTime = 10000;
    const interval = 1000;
    let elapsed = 0;

    const timer = setInterval(async () => {
        try {
            const response = await fetch(`${STATUS_API}/${voteId}/status`);

            if (response.ok) {
                const result = await response.json();

                if (result.status === "CONFIRMED") {
                    clearInterval(timer);
                    show("success");
                    console.log("Voto confirmado:", result);
                    return;
                }
            }

        } catch (e) {}

        elapsed += interval;

        if (elapsed >= maxTime) {
            clearInterval(timer);
            show("error");
        }
    }, interval);
}

function resetFlow() {
    location.reload();
}