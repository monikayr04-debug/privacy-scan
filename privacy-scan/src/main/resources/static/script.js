
async function scanText() {

    const inputText = document.getElementById("inputText").value;

    if (inputText.trim() === "") {
        alert("Please enter some text to scan.");
        return;
    }

    const scanButton = document.getElementById("scanButton");

    scanButton.disabled = true;
    scanButton.innerText = "Scanning...";

    try {

        const response = await fetch("/api/scan", {
            method: "POST",
            headers: {
                "Content-Type": "text/plain"
            },
            body: inputText
        });

        if (!response.ok) {
            throw new Error("Unable to complete scan.");
        }

        const result = await response.json();

        document.getElementById("totalFindings").innerText =
            result.totalFindings;

        document.getElementById("emailCount").innerText =
            result.emailCount;

        document.getElementById("phoneCount").innerText =
            result.phoneCount;

        document.getElementById("privacyScore").innerText =
            result.privacyScore;

        alert("Scan completed successfully!");

    } catch (error) {

        alert("Error: " + error.message);

    } finally {

        scanButton.disabled = false;
        scanButton.innerText = "Scan Now";
    }
}
