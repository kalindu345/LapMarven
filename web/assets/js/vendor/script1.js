const rangeMin = document.getElementById("custom-range-min");
  const rangeMax = document.getElementById("custom-range-max");
  const inputMin = document.getElementById("custom-price-min");
  const inputMax = document.getElementById("custom-price-max");
  const progress = document.getElementById("custom-slider-progress");

  function updateProgress() {
    let minVal = parseInt(rangeMin.value);
    let maxVal = parseInt(rangeMax.value);

    const left = (Math.min(minVal, maxVal) / 1000000) * 100;
    const right = (Math.max(minVal, maxVal) / 1000000) * 100;

    progress.style.left = left + "%";
    progress.style.width = (right - left) + "%";

    inputMin.value = minVal;
    inputMax.value = maxVal;
  }

  function updateFromInputs() {
    let minVal = parseInt(inputMin.value);
    let maxVal = parseInt(inputMax.value);

    if (!isNaN(minVal)) rangeMin.value = minVal;
    if (!isNaN(maxVal)) rangeMax.value = maxVal;

    updateProgress();
  }

  rangeMin.addEventListener("input", updateProgress);
  rangeMax.addEventListener("input", updateProgress);
  inputMin.addEventListener("input", updateFromInputs);
  inputMax.addEventListener("input", updateFromInputs);

  updateProgress(); // Initial render