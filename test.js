const yTextInput = document.getElementById("y-input");
const xTextInput = document.getElementById("x-input");
const checkboxInputs = document.getElementsByName("r");
const buttonDiv = document.querySelector('.button-area');
const submitForm = document.getElementById("submitForm");
const point = document.getElementById("target-dot");


const moveButton = () => {
    const divWidth = buttonDiv.offsetWidth;
    const btnWidth = submitForm.offsetWidth;

    const maxX = divWidth - btnWidth;

    const x = Math.random() * maxX;

    submitForm.style.transform = `translateX(${x}px)`;
}

const checkDistanceAndMove = (event) => {
    if (!submitForm.disabled) {
        return; // If the button is enabled, nothing is done
    }
    const btnRect = submitForm.getBoundingClientRect();
    const mouseX = event.clientX;
    const mouseY = event.clientY;

    // Button center
    const btnCenterX = btnRect.left + btnRect.width / 2;
    const btnCenterY = btnRect.top + btnRect.height / 2;

    // Calculate the distance of the mouse from the center of the button
    const distance = Math.sqrt((mouseX - btnCenterX) ** 2 + (mouseY - btnCenterY) ** 2);

    // Reposition the button if the distance is less than 70 pixels
    if (distance < 70) {
        moveButton();
    }
}

document.addEventListener('mousemove', checkDistanceAndMove);


//Guaranteed selection of only one checkbox
function checkOnlyOne(checkbox) {
    checkboxInputs.forEach((item) => {
        if (item !== checkbox) item.checked = false;
    });
}

checkboxInputs.forEach(function (checkbox) {
    checkbox.addEventListener("click", function () {
        checkOnlyOne(checkbox);
    });
});


function checkTextInput(input) {
    if (input.value.trim() !== "") {
        const yValue = parseFloat(input.value);
        if (!(isNaN(yValue) || yValue < -5 || yValue > 5 || isNaN(input.value))) {
            return true;
        }
    }
    return false;
}

function updateSubmit() {
    let filledFields = 0;
    const xFilled = checkTextInput(xTextInput);
    const yFilled = checkTextInput(yTextInput);
    const rSelected = Array.from(checkboxInputs).some(input => input.checked);

    if (xFilled) {
        filledFields++;
    }
    if (yFilled) {
        filledFields++;
    }
    if (rSelected) {
        filledFields++;
    }

    switch (filledFields) {
        case 1:
            submitForm.style.backgroundPosition = '33.33% 0'; // 1/3 green
            submitForm.disabled = true;
            submitForm.style.cursor = 'not-allowed';
            break;
        case 2:
            submitForm.style.backgroundPosition = "16.66% 0"; // 2/3 green
            submitForm.disabled = true;
            submitForm.style.cursor = 'not-allowed';
            break;
        case 3:
            submitForm.style.backgroundPosition = '0% 0'; // full green
            submitForm.disabled = false;
            submitForm.style.cursor = 'pointer';
            break;
        default:
            submitForm.style.backgroundPosition = '100% 0';
            submitForm.disabled = true;
            submitForm.style.cursor = 'not-allowed';

    }
}

xTextInput.addEventListener("input", updateSubmit);
yTextInput.addEventListener("input", updateSubmit);
checkboxInputs.forEach(input => input.addEventListener("change", updateSubmit));


document.getElementById('myForm').addEventListener('submit', async (event) => {
    event.preventDefault();

    const formData = new FormData(event.target);
    const object = Object.fromEntries(formData.entries());
    const jsonData = JSON.stringify(object);
    let rValue = document.querySelector('input[name="r"]:checked').value;
    let data;
    console.log(object);
    try {
        const response = await fetch('http://localhost:8080/fcgi-bin/server.jar', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: jsonData
        });

        if (!response.ok) {
            throw new Error('Network response was not ok');
        }

        data = await response.json();
        addRowToTable(data);

        Toastify({
            text: "Successfully added",
            duration: 3000,
            gravity: 'top',
            position: 'right',
            style: {
                background: "white",
                borderRadius: "10px"
            },
            avatar: "checkmark.png",
            offset: {
                x: 50,
                y: 20
            },
            className: 'info',
            stopOnFocus: true,
            onClick: function () {
            }
        }).showToast();
        drawDot(data.x, data.y, data.r, data.hit);
    } catch (error) {
        Toastify({
            text: "Error : " + error.message,
            duration: 3000,
            gravity: 'top', // 'top' or 'bottom'
            position: 'right', // 'left', 'center' or 'right'
            style: {
                background: "white",
                borderRadius: "10px"
            },
            avatar: "errormark.png",
            offset: {
                x: 50,
                y: 20
            },
            className: 'info',
            stopOnFocus: true, // Prevents dismissing of toast on hover
            onClick: function () {
            } // Callback after click
        }).showToast();
        drawDot(xTextInput.value, yTextInput.value, rValue, false);
    }
});

function drawDot(x, y, r, hit) {

    const xx = 150 + ((100 / r) * x);
    const yy = 150 - ((100 / r) * y);

    point.setAttribute("cx", xx);
    point.setAttribute("cy", yy);
    point.setAttribute("fill", hit ? "#117554" : "red");
    point.setAttribute("stroke", hit ? "#117554" : "red");
    console.log("A point with " + x + " and " + y + " coordinates was drawn in pixels (" + xx + "," + yy + ") relative to the center of the coordinate axis");
}

function addRowToTable(data) {
    const table = document.getElementById('resultTable').getElementsByTagName('tbody')[0];

    const newRow = table.insertRow(0);

    const cellX = newRow.insertCell(0);
    const cellY = newRow.insertCell(1);
    const cellR = newRow.insertCell(2);
    const cellIn = newRow.insertCell(3);
    const cellDate = newRow.insertCell(4);
    const cellExecTime = newRow.insertCell(5);

    cellX.textContent = data.x;
    cellY.textContent = data.y;
    cellR.textContent = data.r;
    cellIn.textContent = data.hit;
    cellDate.textContent = data.currentTime;
    cellExecTime.textContent = data.execTime.toFixed(8) + " sec";
    var hit = /^true$/i.test(data.hit);
    if (!hit) {
        newRow.style.backgroundColor = "#ff4747";
    } else {
        newRow.style.backgroundColor = "#47ff47";
    }
}