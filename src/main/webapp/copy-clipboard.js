// Event listener for when the DOM content is fully loaded
document.addEventListener("DOMContentLoaded", function() {
    // Select the address container element
    const addressContainer = document.querySelector('.status-container');

    // Add click event listener to the address container
    addressContainer.addEventListener('click', function() {
        // Select the address input field element
        const addressInput = document.getElementById('address');

        // Copy the text inside the address input field
        navigator.clipboard.writeText(addressInput.value).then(function() {
            // Show a temporary alert if copy is successful
            showTemporaryAlert('Address copied to clipboard');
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
