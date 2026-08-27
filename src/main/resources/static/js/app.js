const subjectDefaults = [
    { code: "BCSE101", name: "Data Structures", credits: 4 },
    { code: "BCSE102", name: "Database Management", credits: 4 },
    { code: "BMAT101", name: "Discrete Mathematics", credits: 3 },
    { code: "BCSE103", name: "Object Oriented Programming", credits: 4 }
];

const subjectsBody = document.getElementById("subjects");

function createSubjectRows() {
    subjectsBody.innerHTML = subjectDefaults.map((s, i) => `
        <tr>
            <td><input class="subject-name" data-i="${i}" value="${s.name}" required></td>
            <td><input class="subject-code" data-i="${i}" value="${s.code}" required></td>
            <td><input class="credits" data-i="${i}" type="number" min="1" max="10" value="${s.credits}" required></td>
            <td><input class="mse" data-i="${i}" type="number" min="0" max="30" step="0.01" placeholder="0" required></td>
            <td><input class="ese" data-i="${i}" type="number" min="0" max="70" step="0.01" placeholder="0" required></td>
            <td class="final-cell" id="final-${i}">0</td>
            <td class="grade-cell" id="grade-${i}">—</td>
        </tr>
    `).join("");

    document.querySelectorAll(".mse, .ese").forEach(el => el.addEventListener("input", calculatePreview));
    document.querySelectorAll(".credits").forEach(el => el.addEventListener("input", calculatePreview));
}

function gradeFor(mark) {
    if (mark >= 90) return ["S", 10];
    if (mark >= 80) return ["A", 9];
    if (mark >= 70) return ["B", 8];
    if (mark >= 60) return ["C", 7];
    if (mark >= 50) return ["D", 6];
    if (mark >= 40) return ["E", 5];
    return ["F", 0];
}

function getSubjectData() {
    return [...document.querySelectorAll("#subjects tr")].map((row, i) => {
        const get = cls => row.querySelector("." + cls);
        return {
            subjectName: get("subject-name").value,
            subjectCode: get("subject-code").value,
            credits: Number(get("credits").value),
            mseMarks: Number(get("mse").value || 0),
            eseMarks: Number(get("ese").value || 0)
        };
    });
}

function calculatePreview() {
    const data = getSubjectData();
    let total = 0;
    let weighted = 0;
    let credits = 0;

    data.forEach((s, i) => {
        const finalMarks = s.mseMarks + s.eseMarks;
        const [grade, point] = gradeFor(finalMarks);
        document.getElementById(`final-${i}`).textContent = finalMarks.toFixed(2);
        document.getElementById(`grade-${i}`).textContent = grade;
        total += finalMarks;
        weighted += point * s.credits;
        credits += s.credits;
    });

    const percentage = total / 4;
    const sgpa = credits ? weighted / credits : 0;

    document.getElementById("totalMarks").textContent = `${total.toFixed(2)} / 400`;
    document.getElementById("percentage").textContent = `${percentage.toFixed(2)}%`;
    document.getElementById("sgpa").textContent = sgpa.toFixed(2);
    document.getElementById("status").textContent = data.some(s => s.mseMarks + s.eseMarks < 40) ? "FAIL" : "PASS";
}

document.getElementById("resultForm").addEventListener("submit", async e => {
    e.preventDefault();

    const subjects = getSubjectData();
    const request = {
        rollNo: document.getElementById("rollNo").value,
        studentName: document.getElementById("studentName").value,
        branch: document.getElementById("branch").value,
        semester: Number(document.getElementById("semester").value),
        academicYear: document.getElementById("academicYear").value,
        subjects
    };

    try {
        const response = await fetch("/api/results", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(request)
        });

        const data = await response.json();

        if (!response.ok) {
            throw new Error(data.message || "Unable to save result.");
        }

        showSavedResult(data);
        alert("Result calculated and saved successfully.");
    } catch (error) {
        alert(error.message);
    }
});

function showSavedResult(data) {
    document.getElementById("savedCard").classList.remove("hidden");
    document.getElementById("savedText").textContent =
        `${data.studentName} • ${data.rollNo} • Semester ${data.semester}`;

    document.getElementById("resultPreview").innerHTML = `
        <div class="preview-grid">
            <div class="preview-item"><span>Total Marks</span><strong>${data.totalMarks} / 400</strong></div>
            <div class="preview-item"><span>Percentage</span><strong>${data.percentage}%</strong></div>
            <div class="preview-item"><span>SGPA</span><strong>${data.sgpa}</strong></div>
            <div class="preview-item"><span>Result ID</span><strong>#${data.id}</strong></div>
        </div>
    `;
}

document.getElementById("resetBtn").addEventListener("click", () => {
    document.getElementById("resultForm").reset();
    createSubjectRows();
    document.getElementById("savedCard").classList.add("hidden");
    calculatePreview();
});

document.getElementById("searchBtn").addEventListener("click", async () => {
    const rollNo = document.getElementById("searchRoll").value.trim();
    const history = document.getElementById("history");

    if (!rollNo) {
        history.innerHTML = `<div class="error">Enter a roll number.</div>`;
        return;
    }

    try {
        const response = await fetch(`/api/results?rollNo=${encodeURIComponent(rollNo)}`);
        const results = await response.json();

        if (!results.length) {
            history.innerHTML = `<div class="empty">No saved result found for ${rollNo}.</div>`;
            return;
        }

        history.innerHTML = results.map(r => `
            <div class="history-item">
                <div class="head">
                    <div>
                        <strong>${r.studentName}</strong>
                        <div class="empty">Semester ${r.semester} • ${r.academicYear}</div>
                    </div>
                    <strong>SGPA ${r.sgpa}</strong>
                </div>
                <table class="mini-table">
                    <thead>
                        <tr><th>Subject</th><th>MSE</th><th>ESE</th><th>Total</th><th>Grade</th></tr>
                    </thead>
                    <tbody>
                        ${r.subjects.map(s => `
                            <tr>
                                <td>${s.subjectName}</td>
                                <td>${s.mseMarks}</td>
                                <td>${s.eseMarks}</td>
                                <td>${s.finalMarks}</td>
                                <td>${s.grade}</td>
                            </tr>
                        `).join("")}
                    </tbody>
                </table>
            </div>
        `).join("");
    } catch (error) {
        history.innerHTML = `<div class="error">Could not connect to the server.</div>`;
    }
});

document.getElementById("themeBtn").addEventListener("click", () => {
    document.body.classList.toggle("light");
    document.getElementById("themeBtn").textContent =
        document.body.classList.contains("light") ? "☀" : "☾";
});

createSubjectRows();
calculatePreview();
