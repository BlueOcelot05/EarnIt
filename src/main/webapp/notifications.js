// Event listener for when the DOM content is fully loaded
document.addEventListener('DOMContentLoaded', () => {

    // Select the notifications container element
    const notificationsContainer = document.getElementById('notifications-container');
    // Get email from session storage
    const email = sessionStorage.getItem('logg'); // get email from session

    // Check if the email exists in session storage
    if (!email) {
        console.error("No email found in session");
        return;
    }

    console.log('Email from session: ', email); //temp debug

    // Function to fetch notifications from the server
    async function fetchNotifications() {
        try {
            const response = await fetch(`./api/notifications/${encodeURIComponent(email)}`);
            const notifications = await response.json();

            console.log('Fetched notifications:', notifications); // temp debug

            // Add each notification to the notifications container
            notifications.forEach((notification, index) => {
                addNotification(notification.text, notification.date, index);
            });
        } catch (error) {
            console.error('Error fetching notification: ', error);
        }
    }

    /**
     * Adds a notification to the notifications container.
     *
     * @param content the content of the notification
     * @param date the date of the notification
     * @param index the index of the notification
     */
    function addNotification(content, date, index) {
        // Create the main notification container
        const notification = document.createElement('div');
        notification.className = 'accordion';

        const notificationDiv = document.createElement('div');
        notificationDiv.className = 'notification';
        notificationDiv.id = `notification-${index }`;

        // Create the notification header
        const notificationHeader = document.createElement('div');
        notificationHeader.className = 'accordion-header';
        notification.appendChild(notificationHeader);

        // Add the notification title
        const notificationTitle = document.createElement('div');
        notificationTitle.className = 'title';
        notificationTitle.textContent = 'Notification';
        notificationHeader.appendChild(notificationTitle);

        // Add the notification date
        const notificationDate = document.createElement('div');
        notificationDate.className = 'date';
        notificationDate.textContent = date;
        notificationHeader.appendChild(notificationDate);

        // Add the arrow icon
        const arrow = document.createElement('div');
        arrow.className = 'arrow';
        arrow.innerHTML = '&#9662;'; // downward arrow
        notificationHeader.appendChild(arrow);

        // Create the accordion content wrapper
        const accordionContentWrapper = document.createElement('div');
        accordionContentWrapper.className = 'accordion-content-wrapper';
        notification.appendChild(accordionContentWrapper);

        // Add the accordion content
        const accordionContent = document.createElement('div');
        accordionContent.className = 'accordion-content';
        accordionContent.textContent = content;
        accordionContentWrapper.appendChild(accordionContent);

        // Add the action button
        const button = document.createElement('button');
        button.className = 'notification-button';
        button.textContent = 'Action'; // change later
        accordionContent.appendChild(button);

        // Toggle the active class on the notification when the header is clicked
        notificationHeader.addEventListener('click', () => {
            notification.classList.toggle('active');
        });

        // Append the notification to the notifications container
        notificationsContainer.appendChild(notification);

        // Example switch statement for different button actions based on notification title
        // const button = document.createElement('button');
        // button.className = 'notification-button';
        //
        // switch (title) {
        //     case 'Tax reminder':
        //         button.textContent = 'Go to file taxes';
        //         break;
        //
        //     case 'Welcome! To set up your account, provide further details':
        //         button.textContent = 'Set up account';
        //         break;
        //
        //     case 'Form approved':
        //         button.textContent = 'Download and send form';
        //         break;
        //
        //     case 'Form reviewed, changes necessary':
        //         button.textContent = 'Make changes';
        //         break;
        //
        //     default:
        //         button.textContent = 'Action';
        // }
    }

    // Fetch notifications on page load
    fetchNotifications();

    // Example notifications for testing
    // addNotification('Tax reminder', '2024 September 25th', 'Your tax payment is due on 2024 September 25th. Please ensure that you complete your payment before the deadline.');
    // addNotification('Welcome! To set up your account, provide further details', '2024 September 25th', 'Please complete the setup of your account by providing further details.');
    // addNotification('Form approved', '2024 September 25th', 'Your form has been approved. Please download and send it.');
    // addNotification('Form reviewed, changes necessary', '2024 September 25th', 'Your form has been reviewed. Changes are necessary.');
});
