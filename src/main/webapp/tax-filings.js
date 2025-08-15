document.addEventListener("DOMContentLoaded", function () {
    let filingsData = [];
    let expensesData = [];

    // Function to get the quarter of the year based on the month
    function getQuarter(month) {
        return Math.floor(month / 3) + 1;
    }

    // Event listener for submit button
    document.getElementById('submit-btn').addEventListener('click', function (event) {
        income(event, logg);
    });

    // Event listener for the expense submit
    document.getElementById('expense-submit-btn').addEventListener('click', function (event) {
        writeoff(event, logg);
    });

    const logg = sessionStorage.getItem('logg');  // Retrieve email from session
    console.log('logg:', logg);

    if (logg !== null) {
        fetchEarnings(logg);
        fetchWriteOffs(logg);
    }

    // Function to handle income submission
    async function income(event, logg) {
        event.preventDefault();
        console.log('Button clicked, form submission prevented');

        const date = document.getElementById('date-earnings').value;
        const money = document.getElementById('total-earnings').value;

        if (!date || !money) {
            alert('Please fill in both date and total earnings.');
            return;
        }

        console.log('date:', date.toString());
        console.log('money:', money.toString());

        if (logg) {
            try {
                const response = await fetch('./api/earnings', {
                    method: 'PUT',
                    headers: {
                        'Content-Type': 'application/x-www-form-urlencoded'
                    },
                    body: `email=${encodeURIComponent(logg.toString())}&money=${encodeURIComponent(money.toString())}&date=${encodeURIComponent(date.toString())}`
                });

                console.log('Response status:', response.status);

                if (response.ok) {
                    const result = await response.json();
                    console.log('Response data:', result);
                }
            } catch (error) {
                console.error('Error:', error);
                alert('Login failed: ' + error.message);
            }
        } else {
            alert('You are not logged in');
        }
    }

    // Function to handle writeoff submission
    async function writeoff(event, logg) {
        event.preventDefault();
        console.log('Button clicked, form submission prevented');

        const date = document.getElementById('date-expense').value;
        const money = document.getElementById('expense-vat').value;
        const name = document.getElementById('item-name').value;

        if (!date || !money || !name) {
            alert('Please fill in date, item name, and VAT amount.');
            return;
        }

        console.log('date:', date.toString());
        console.log('money:', money.toString());

        if (logg) {
            try {
                const response = await fetch('./api/writeoffs', {
                    method: 'PUT',
                    headers: {
                        'Content-Type': 'application/x-www-form-urlencoded'
                    },
                    body: `email=${encodeURIComponent(logg.toString())}&money=${encodeURIComponent(money.toString())}&date=${encodeURIComponent(date.toString())}&name=${encodeURIComponent(name.toString())}`
                });

                console.log('Response status:', response.status);

                if (response.ok) {
                    const result = await response.json();
                    console.log('Response data:', result);
                    location.reload(); // reload so that chart updates
                }
            } catch (error) {
                console.error('Error:', error);
                alert('Login failed: ' + error.message);
            }
        } else {
            alert('You are not logged in');
        }
    }

    // Function to fetch writeoffs
    async function fetchWriteOffs(logg) {
        try {
            const response = await fetch('./api/writeoffs', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/x-www-form-urlencoded'
                },
                body: `email=${encodeURIComponent(logg)}`
            });
            console.log('Response status:', response.status);

            if (response.ok) {
                const data = await response.json();
                console.log('Tax history data:', data);
                populateWriteOffs(data);
            } else {
                console.error('Failed to fetch tax history');
            }
        } catch (error) {
            console.error('Error:', error);
        }
    }

    // Function to fetch earnings
    async function fetchEarnings(logg) {
        try {
            const response = await fetch('./api/earnings', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/x-www-form-urlencoded'
                },
                body: `email=${encodeURIComponent(logg)}`
            });
            console.log('Response status:', response.status);

            if (response.ok) {
                const data = await response.json();
                console.log('Tax history data:', data);
                populateIncome(data);
            } else {
                console.error('Failed to fetch tax history');
            }
        } catch (error) {
            console.error('Error:', error);
        }
    }

    // Function to populate income data
    function populateIncome(data) {
        data.forEach(entry => {
            const totalEarnings = entry.earnings;
            const dateEarnings = entry.date;
            const ide = entry.ide;
            const vatAmount = totalEarnings * 0.21;

            const earningsAfterTax = totalEarnings - vatAmount;
            const dynamicBoxContainer = document.getElementById('dynamic-box-container');
            filingsData.push({ totalEarnings, vatAmount, earningsAfterTax, dateEarnings, year: new Date(dateEarnings).getFullYear(), quarter: getQuarter(new Date(dateEarnings).getMonth()), ide });
            renderDynamicBoxes(dynamicBoxContainer);
        });
    }

    // Function to populate writeoff data
    function populateWriteOffs(data) {
        data.forEach(entry => {
            const itemName = entry.description;
            const dateExpense = entry.date;
            const expenseVat = entry.earnings;
            const ids = entry.ids;
            const dynamicBoxContainer = document.getElementById('dynamic-box-container');
            expensesData.push({ itemName, expenseVat, dateExpense, year: new Date(dateExpense).getFullYear(), quarter: getQuarter(new Date(dateExpense).getMonth()), ids });
            renderDynamicBoxes(dynamicBoxContainer);
        });
    }

    // Function to render dynamic boxes for filings and expenses
    function renderDynamicBoxes(container) {
        container.innerHTML = '';

        // if no data of filings submitted yet, print the thing
        if (filingsData.length === 0 && expensesData.length === 0) {
            container.innerHTML = '<p>Add earning filings and write-offs and find them here.</p>';
            return;
        }

        filingsData.sort((a, b) => {
            if (b.year === a.year) {
                return b.quarter - a.quarter;
            }
            return b.year - a.year;
        });

        let currentQuarter = null;

        filingsData.forEach((filing, index) => {
            if (currentQuarter !== `${filing.year}-Q${filing.quarter}`) {
                currentQuarter = `${filing.year}-Q${filing.quarter}`;
                const quarterHeading = document.createElement('div');
                quarterHeading.className = 'filing-status';
                quarterHeading.id = `quarter-${filing.quarter}-${filing.year}`;
                quarterHeading.style.marginTop = '1em';
                quarterHeading.innerHTML = `
                <div class="filings-left">
                    <h4>Quarter ${filing.quarter}, ${filing.year}</h4>
                </div>
                <div class="filings-right">
                    <div class="checkbox-group">
                        <label class="checkbox-label">
                            <input type="checkbox" class="filing-complete-checkbox" data-year="${filing.year}" data-quarter="${filing.quarter}">
                            Filing Complete
                        </label>
                    </div>
                    <button type="button" class="submit-btn file-quarter-btn" id="submit-btn file-quarter-btn" data-year="${filing.year}" data-quarter="${filing.quarter}">
                        File Quarter in Belastingdienst
                        <img src="images/arrow_right-white.svg" alt="Arrow" class="arrow-icon-white">
                    </button>
                </div>
            `;
                container.appendChild(quarterHeading);
            }

            const outerBox = document.createElement('div');
            outerBox.className = 'outer-box';

            const innerBox1 = document.createElement('div');
            innerBox1.className = 'inner-box';

            const revenue = document.createElement('div');
            revenue.className = 'box-content';
            revenue.innerHTML = `Revenue (Before VAT): <span>€${filing.totalEarnings.toFixed(2)}</span>`;

            const vat = document.createElement('div');
            vat.className = 'box-content';
            vat.innerHTML = `VAT (21%): <span>€${filing.vatAmount.toFixed(2)}</span>`;

            const separator = document.createElement('div');
            separator.className = 'separator';

            const earnings = document.createElement('div');
            earnings.className = 'box-content';
            earnings.innerHTML = `Earnings (After VAT): <span>€${filing.earningsAfterTax.toFixed(2)}</span>`;

            innerBox1.appendChild(revenue);
            innerBox1.appendChild(vat);
            innerBox1.appendChild(separator);
            innerBox1.appendChild(earnings);

            const innerBox2 = document.createElement('div');
            innerBox2.className = 'inner-box';

            const filedDate = document.createElement('div');
            filedDate.className = 'filed-date';
            filedDate.textContent = `Filed for: ${new Date(filing.dateEarnings).toLocaleDateString('en-GB')}`;

            const removeButton = document.createElement('button');
            removeButton.className = 'remove-btn';
            removeButton.innerHTML = 'Remove';
            removeButton.setAttribute('data-year', filing.year);
            removeButton.setAttribute('data-quarter', filing.quarter);
            removeButton.setAttribute('data-id', filing.ide);

            const fileQuarterButtons = document.querySelectorAll('.file-quarter-btn');
            fileQuarterButtons.forEach(button => {
                button.addEventListener('click', function () {
                    const year = this.dataset.year;
                    const quarter = this.dataset.quarter;
                    window.location.href = `walkthrough.html?year=${year}&quarter=${quarter}`;
                });
            });

            removeButton.addEventListener('click', function () {
                console.log(removeButton.getAttribute('data-id'));
                filingsData.splice(index, 1);
                renderDynamicBoxes(container);
                try {
                    fetch('./api/earnings', {
                        method: 'DELETE',
                        headers: {
                            'Content-Type': 'application/x-www-form-urlencoded'
                        },
                        body: `ids=${encodeURIComponent(removeButton.getAttribute('data-id'))}`
                    });
                } catch (error) {
                    console.error('Error:', error);
                }
            });

            innerBox2.appendChild(filedDate);
            innerBox2.appendChild(removeButton);

            outerBox.appendChild(innerBox1);
            outerBox.appendChild(innerBox2);

            container.appendChild(outerBox);
        });

        expensesData.forEach((expense, index) => {
            if (currentQuarter !== `${expense.year}-Q${expense.quarter}`) {
                currentQuarter = `${expense.year}-Q${expense.quarter}`;
                const quarterHeading = document.createElement('div');
                quarterHeading.className = 'filing-status';
                quarterHeading.id = `quarter-${expense.quarter}-${expense.year}`;
                quarterHeading.style.marginTop = '1em';
                quarterHeading.innerHTML = `
        <div class="filings-left">
            <h4>Quarter ${expense.quarter}, ${expense.year}</h4>
        </div>
        <div class="filings-right">
            <div class="checkbox-group">
                <label class="checkbox-label">
                    <input type="checkbox" class="filing-complete-checkbox" data-year="${expense.year}" data-quarter="${expense.quarter}">
                    Filing Complete
                </label>
            </div>
            <button type="button" class="submit-btn file-quarter-btn" data-year="${expense.year}" data-quarter="${expense.quarter}">
                File Quarter in Belastingdienst
                <img src="images/arrow_right-white.svg" alt="Arrow" class="arrow-icon-white">
            </button>
        </div>
    `;
                container.appendChild(quarterHeading);
            }

            const outerBox = document.createElement('div');
            outerBox.className = 'outer-box';
            outerBox.style.backgroundColor = '#E3E3E3';

            const innerBox1 = document.createElement('div');
            innerBox1.className = 'inner-box';

            const expenseName = document.createElement('div');
            expenseName.className = 'box-content';
            expenseName.innerHTML = `Expense Name: <span>${expense.itemName}</span>`;

            const separator = document.createElement('div');
            separator.className = 'separator';

            const expenseVat = document.createElement('div');
            expenseVat.className = 'box-content';
            expenseVat.innerHTML = `VAT (21%): <span>€${expense.expenseVat.toFixed(2)}</span>`;

            innerBox1.appendChild(expenseName);
            innerBox1.appendChild(separator);
            innerBox1.appendChild(expenseVat);

            const innerBox2 = document.createElement('div');
            innerBox2.className = 'inner-box';

            const filedDate = document.createElement('div');
            filedDate.className = 'filed-date';
            filedDate.textContent = `Filed for: ${new Date(expense.dateExpense).toLocaleDateString('en-GB')}`;

            const removeButton = document.createElement('button');
            removeButton.className = 'remove-btn';
            removeButton.innerHTML = 'Remove';
            removeButton.setAttribute('data-year', expense.year);
            removeButton.setAttribute('data-quarter', expense.quarter);
            removeButton.setAttribute('data-id', expense.ids);

            removeButton.addEventListener('click', function () {
                console.log(removeButton.getAttribute('data-id'));
                expensesData.splice(index, 1);
                renderDynamicBoxes(container);
                try {
                    fetch('./api/writeoffs', {
                        method: 'DELETE',
                        headers: {
                            'Content-Type': 'application/x-www-form-urlencoded'
                        },
                        body: `ids=${encodeURIComponent(removeButton.getAttribute('data-id'))}`
                    });
                } catch (error) {
                    console.error('Error:', error);
                }
            });

            innerBox2.appendChild(filedDate);
            innerBox2.appendChild(removeButton);

            outerBox.appendChild(innerBox1);
            outerBox.appendChild(innerBox2);

            container.appendChild(outerBox);
        });

        // Event listeners for filing complete checkboxes
        document.querySelectorAll('.filing-complete-checkbox').forEach((checkbox, idx) => {
            checkbox.addEventListener('change', function () {
                const year = this.getAttribute('data-year');
                const quarter = this.getAttribute('data-quarter');
                const g = "Q" + quarter + "-" + year;
                const button = container.querySelectorAll('.file-quarter-btn')[idx];
                if (this.checked) {
                    try {
                        fetch('./api/taxcomplete', {
                            method: 'POST',
                            headers: {
                                'Content-Type': 'application/x-www-form-urlencoded'
                            },
                            body: `quarter=${encodeURIComponent(g)}&email=${encodeURIComponent(logg)}&success=${encodeURIComponent(true)}`
                        });
                        console.log('Response status:', response.status);
                    } catch (error) {
                        console.error('Error:', error);
                    }
                    button.style.backgroundColor = '#E3E3E3';
                    button.textContent = 'Filing Complete';
                    button.disabled = true;
                    button.style.cursor = 'not-allowed';
                    console.log(`Checkbox for year ${year} and quarter ${quarter} is checked.`);
                } else {
                    try {
                        fetch('./api/taxcomplete', {
                            method: 'POST',
                            headers: {
                                'Content-Type': 'application/x-www-form-urlencoded'
                            },
                            body: `quarter=${encodeURIComponent(g)}&email=${encodeURIComponent(logg)}&success=${encodeURIComponent(false)}`
                        });
                    } catch (error) {
                        console.error('Error:', error);
                    }
                    button.style.backgroundColor = '';
                    button.innerHTML = 'File Quarter in Belastingdienst <img src="images/arrow_right-white.svg" alt="Arrow" class="arrow-icon-white">';
                    button.disabled = false;
                    button.style.cursor = 'pointer';
                    console.log(`Checkbox for year ${year} and quarter ${quarter} is unchecked.`);
                }
            });
        });
    }

    let maxEarn = 0;
    let maxWrite = 0;

    // Function to get the maximum writeoff ID
    async function getMaxWritoffs() {
        try {
            const response = await fetch('./api/maxes/tax', {
                method: 'GET'
            });
            console.log('Response status:', response.status);
            if (response.ok) {
                const data = await response.json();
                maxWrite = data;
                console.log('Biggest id writeoff', data);
            } else {
                console.error('Failed to fetch tax history');
            }
        } catch (error) {
            console.error('Error:', error);
        }
    }

    // Function to get the maximum income ID
    async function getMaxIncome() {
        try {
            const response = await fetch('./api/maxes/earn', {
                method: 'GET'
            });
            console.log('Response status:', response.status);
            if (response.ok) {
                const data = await response.json();
                maxEarn = data;
                console.log('Biggest id earning', data);
            } else {
                console.error('Failed to fetch tax history');
            }
        } catch (error) {
            console.error('Error:', error);
        }
    }

    // Function to handle form submission for income
    function handleFormSubmission(event) {
        event.preventDefault();

        const totalEarnings = parseFloat(document.getElementById('total-earnings').value.replace(/,/g, '.'));
        const dateEarnings = document.getElementById('date-earnings').value;
        const vatAmount = totalEarnings * 0.21;
        const earningsAfterTax = totalEarnings - vatAmount;
        getMaxIncome();
        const ide = maxEarn;
        const dynamicBoxContainer = document.getElementById('dynamic-box-container');
        filingsData.push({ totalEarnings, vatAmount, earningsAfterTax, dateEarnings, year: new Date(dateEarnings).getFullYear(), quarter: getQuarter(new Date(dateEarnings).getMonth()), ide });
        renderDynamicBoxes(dynamicBoxContainer);
    }

    // Function to handle form submission for expenses
    function handleExpenseFormSubmission(event) {
        event.preventDefault();

        const itemName = document.getElementById('item-name').value;
        const dateExpense = document.getElementById('date-expense').value;
        const expenseVat = parseFloat(document.getElementById('expense-vat').value.replace(/,/g, '.'));
        getMaxWritoffs();
        const ids = maxWrite;
        const dynamicBoxContainer = document.getElementById('dynamic-box-container');
        expensesData.push({ itemName, expenseVat, dateExpense, year: new Date(dateExpense).getFullYear(), quarter: getQuarter(new Date(dateExpense).getMonth()), ids });
        renderDynamicBoxes(dynamicBoxContainer);
    }

    // Function to update VAT and earnings fields
    function updateVatAndEarnings() {
        const totalEarnings = parseFloat(document.getElementById('total-earnings').value.replace(/,/g, '.')) || 0;
        const vatAmount = totalEarnings * 0.21;
        const earningsAfterTax = totalEarnings - vatAmount;
        document.getElementById('vat').value = `€${vatAmount.toFixed(2)}`;
        document.getElementById('earnings-after-tax').value = `€${earningsAfterTax.toFixed(2)}`;
    }

    // Function to update expense VAT field
    function updateExpenseVat() {
        const expenseVat = parseFloat(document.getElementById('expense-vat').value.replace(/,/g, '.')) || 0;
        document.getElementById('display-expense-vat').value = `€${expenseVat.toFixed(2)}`;
    }

    // Function to restrict input to numbers and dots
    function restrictInputToNumbersAndDot(event) {
        const char = String.fromCharCode(event.which);
        if (!(/[0-9.,]/.test(char))) {
            event.preventDefault();
        }
    }

    // Adjust margins for specific elements
    document.querySelector('.income-input-cont').style.marginTop = '10em';
    document.querySelectorAll('.income-input-cont')[1].style.marginTop = '2em';
    document.querySelector('.tax-filings-history').style.marginTop = '10em';

    const submitBtn = document.getElementById('submit-btn');
    submitBtn.addEventListener('click', handleFormSubmission);

    const expenseSubmitBtn = document.getElementById('expense-submit-btn');
    expenseSubmitBtn.addEventListener('click', handleExpenseFormSubmission);

    const totalEarningsInput = document.getElementById('total-earnings');
    totalEarningsInput.addEventListener('input', updateVatAndEarnings);
    totalEarningsInput.addEventListener('keypress', restrictInputToNumbersAndDot);

    const expenseVatInput = document.getElementById('expense-vat');
    expenseVatInput.addEventListener('input', updateExpenseVat);
    expenseVatInput.addEventListener('keypress', restrictInputToNumbersAndDot);
});
