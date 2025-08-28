async function calculate(op) {
    const a = document.getElementById("a").value;
    const b = document.getElementById("b").value;
    const response = await fetch(`/calculate?op=${op}&a=${a}&b=${b}`);
    const result = await response.text();
    document.getElementById("result").innerText = result;
}
