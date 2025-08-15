// Event listener for when the DOM content is fully loaded
document.addEventListener("DOMContentLoaded", function() {
    // Select the copy button element
    const copyButton = document.querySelector('.copy-button');
    // Select the total earnings input field element
    const totalEarningsField = document.getElementById('total-earnings');
    // Select the VAT copy button element
    const vatCopyButton = document.querySelector('.copy-vat-button');
    // Select the VAT amount input field element
    const vatField = document.getElementById('vat-amount');

    // Define the total earnings amount
    const totalEarnings = 5000.00;
    // Format and set the total earnings value in the input field
    totalEarningsField.value = new Intl.NumberFormat('de-DE', { style: 'currency', currency: 'EUR' }).format(totalEarnings);

    // Calculate the VAT amount (21% of total earnings)
    const vatAmount = totalEarnings * 0.21;
    // Format and set the VAT amount value in the input field
    vatField.value = new Intl.NumberFormat('de-DE', { style: 'currency', currency: 'EUR' }).format(vatAmount);

    // Add click event listener to the copy button
    copyButton.addEventListener('click', function() {
        // Select the total earnings input field text
        totalEarningsField.select();
        totalEarningsField.setSelectionRange(0, 99999);

        // Copy the text inside the total earnings input field
        navigator.clipboard.writeText(totalEarningsField.value).then(function() {
            // Show a temporary alert if copy is successful
            showTemporaryAlert('Total earnings copied to clipboard');
        }).catch(function(error) {
            // Log an error message if copy fails
            console.error('Error copying text: ', error);
        });
    });

    // Add click event listener to the VAT copy button
    vatCopyButton.addEventListener('click', function() {
        // Select the VAT amount input field text
        vatField.select();
        vatField.setSelectionRange(0, 99999);

        // Copy the text inside the VAT amount input field
        navigator.clipboard.writeText(vatField.value).then(function() {
            // Show a temporary alert if copy is successful
            showTemporaryAlert('VAT amount copied to clipboard');
        }).catch(function(error) {
            // Log an error message if copy fails
            console.error('Error copying text: ', error);
        });
    });

    /**
     * Displays a temporary alert message on the screen.
     *
     * @param message the message to display in the alert
     */
    function showTemporaryAlert(message) {
        // Create a div element for the alert message
        const alertMessage = document.createElement('div');
        alertMessage.textContent = message;
        alertMessage.className = 'temporary-alert';
        document.body.appendChild(alertMessage);

        // Remove the alert after 2 seconds
        setTimeout(function() {
            document.body.removeChild(alertMessage);
        }, 2000);
    }
});
