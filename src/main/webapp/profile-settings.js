// Event listener for when the DOM content is fully loaded
document.addEventListener("DOMContentLoaded", async function () {
    console.log("DOMContentLoaded event fired");

    // Retrieve user and admin login status from session storage
    const log = sessionStorage.getItem("logg");
    const adminLog = sessionStorage.getItem("adminlog");

    try {
        const response = await fetch('./api/settings', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/x-www-form-urlencoded'
            },
            body: `email=${encodeURIComponent(log)}`
        });
        console.log('Response status:', response.status);
        if (response.ok) {
            const result = await response.json();
            document.getElementById("full-name").value=result.name
            document.getElementById("email").value=result.email
            document.getElementById("phone").value=result.phone
            document.getElementById("address").value=result.address
            document.getElementById("btw").value=result.btw
        }
    } catch (error) {
        console.error('Error:', error);
        alert('Login failed: ' + error.message);
    }
    // Get the current page from the URL
    const currentPage = window.location.pathname.split('/').pop();

    // If the current page is staff-profile-settings.html
    if (currentPage === 'staff-profile-settings.html') {
        // Redirect non-logged in/ non-admin to login-admin.html
        if (!adminLog) {
            window.location.href = 'login-admin.html';
            return;
        }
    } else {
        // Redirect non-logged in users to login-user.html
        if (!log && !adminLog) {
            window.location.href = 'login-user.html';
            return;
        }
    }

    // Get references to DOM elements
    const changeDetailsBtn = document.getElementById("change-details-btn");
    const inputs = document.querySelectorAll("#profile-form input[readonly]");
    const logoutButton = document.getElementById('logout-button');
    const deleteButton = document.getElementById('delete-button')

    console.log("Change Details Button:", changeDetailsBtn);
    console.log("Logout Button:", logoutButton);

    // Prevent focusing on read-only inputs
    inputs.forEach(input => {
        input.addEventListener("focus", function (event) {
            if (input.readOnly) {
                event.preventDefault();
                input.blur();
                console.log("Prevented focus on read-only input:", input);
            }
        });
    });

    // Event listener for the "Change Details" button
    changeDetailsBtn.addEventListener("click", function () {
        console.log("Change Details button clicked");

        // Check if the button text includes "Save Details"
        const isEditable = changeDetailsBtn.textContent.includes("Save Details");

        // Toggle the read-only status and CSS class of the inputs
        inputs.forEach(input => {
            input.readOnly = isEditable;
            if (isEditable) {
                input.classList.remove("editable");
                input.classList.add("readonly");
                console.log("Set input to read-only:", input);
            } else {
                input.classList.remove("readonly");
                input.classList.add("editable");
                console.log("Set input to editable:", input);
            }
        });

        // Toggle the button text and CSS class
        changeDetailsBtn.textContent = isEditable ? "Change Details" : "Save Details";
        changeDetailsBtn.classList.toggle("save-details-btn", !isEditable);
    });

    // Event listener for the "Logout" button
    logoutButton.addEventListener('click', () => {
        console.log("Logout button clicked");
        sessionStorage.removeItem('logg');
        sessionStorage.removeItem('adminlog');
        window.location.href = 'login-user.html';
    });
    deleteButton.addEventListener("click", () => {
        console.log("Delete button clicked");
        try {
            fetch('./api/settings', {
                method: 'DELETE',
                headers: {
                    'Content-Type': 'application/x-www-form-urlencoded'
                },
                body: `email=${encodeURIComponent(log)}`
            });
            console.log("User deleted successfully");
        } catch (error) {
            console.error('Error:', error);
            alert("Failed to delete user");
        }
        sessionStorage.removeItem("logg")
        window.location.href = 'login-user.html';
    })
});
