// Event listener for when the DOM content is fully loaded
document.addEventListener("DOMContentLoaded", function() {
    // Retrieve 'logg' and 'adminlog' items from session storage
    const log = sessionStorage.getItem("logg");
    const adminLog = sessionStorage.getItem("adminlog");

    // Redirect to the login page if neither 'logg' nor 'adminlog' is present in session storage
    if (!log && !adminLog) {
        window.location.href = 'login-user.html';
    } else {
        // Show the body if authenticated
        document.body.classList.remove('hidden');
    }
});
