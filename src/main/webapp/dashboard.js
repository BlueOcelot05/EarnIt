function scrollToIncomeInput() {
    const section = document.getElementById('income-input-cont');
    if (section) {
        section.scrollIntoView({
            behavior: 'smooth',
            block: 'start'
        });
    }
}

document.addEventListener("DOMContentLoaded", async function () {

    // redirect to location on page
    const redirectTo = sessionStorage.getItem('redirectTo');
    if (redirectTo) {
        const section = document.querySelector(redirectTo);
        if (section) {
            section.scrollIntoView({
                behavior: 'smooth',
                block: 'start'
            });
        }
        sessionStorage.removeItem('redirectTo');
    }

    const email = sessionStorage.getItem('logg');

    if (!email) {
        console.error("No email found in session storage.");
        return;
    }

    await document.fonts.load('14px "Inter"');

    try {
        const response = await fetch('./api/dashboard/quarterlydata', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/x-www-form-urlencoded'
            },
            body: `email=${encodeURIComponent(email)}`
        });

        if (response.ok) {
            const data = await response.json();
            console.log('Tax history data:', data);

            let earnings = data.earnings;
            let writeOffs = data.writeOffs;

            const totalEarnings = data.totalEarnings;
            const lastQuarterEarnings = data.lastQuarterEarnings;
            const previousQuarterEarnings = data.previousQuarterEarnings;
            const vatDue = data.vatDue;

            earnings = earnings.reverse();
            writeOffs = writeOffs.reverse();


            // update yearly income
            document.getElementById('yearly-income').textContent = `€${totalEarnings.toLocaleString()}`;

            // update quarterly
            document.getElementById('quarterly-income').textContent = `€${lastQuarterEarnings.toLocaleString()}`;

            // Update VAT
            document.getElementById('taxes-due').textContent = `€${vatDue.toLocaleString()}`;

            // calculate percentage change
            let percentageChange = (previousQuarterEarnings !== 0) ? ((lastQuarterEarnings - previousQuarterEarnings) / previousQuarterEarnings) * 100 : 0;
            const quarterlyPercentageElem = document.getElementById('quarterly-percentage');
            quarterlyPercentageElem.textContent = `${percentageChange.toFixed(2)}%`;


            let labels = data.quarters;

            labels = labels.reverse();

            const ctx = document.getElementById('incomeCanvas').getContext('2d');
            const yearlyIncomeChart = new Chart(ctx, {
                type: 'bar',
                data: {
                    labels: labels,
                    datasets: [
                        {
                            label: 'Earnings',
                            data: earnings,
                            backgroundColor: 'rgba(54, 162, 235, 0.5)',
                            borderColor: 'rgba(54, 162, 235, 1)',
                            borderWidth: 1
                        },
                        {
                            label: 'Write-offs',
                            data: writeOffs,
                            backgroundColor: 'rgba(255, 99, 132, 0.5)',
                            borderColor: 'rgba(255, 99, 132, 1)',
                            borderWidth: 1
                        }
                    ]
                },
                options: {
                    scales: {
                        y: {
                            beginAtZero: true
                        }
                    }
                }
            });
        } else {
            console.error('Failed to fetch quarterly data');
        }
    } catch (error) {
        console.error('Error:', error);
    }

    function calculatePreviousQuarters() {
        const quarters = [];
        const now = new Date();

        for (let i = 0; i < 4; i++) {
            const month = now.getMonth() + 1;
            const year = now.getFullYear();
            const quarter = Math.floor((month - 1) / 3) + 1;
            quarters.push(`Q${quarter}-${year}`);
            now.setMonth(now.getMonth() - 3);
        }
        return quarters; // maintian order
    }


    // Temp notification data. will be fetched
    async function fetchNotifications() {
        try {
            const response = await fetch(`./api/notifications/${encodeURIComponent(email)}`);
            const notifications = await response.json();

            console.log('Fetched notifications:', notifications);

            const notificationsContainer = document.querySelector('.bottom-section .notifications-container');
            notificationsContainer.innerHTML = '';

            document.getElementById('dashboard-notification-count').textContent = notifications.length;

            notifications.forEach((notification, index) => {
                const notificationDiv = document.createElement('div');
                notificationDiv.className = 'notification';
                notificationDiv.id = `notification-${index + 1}`;

                const notificationContent = document.createElement('div');
                notificationContent.className = 'notification-content';

                const messageP = document.createElement('p');
                messageP.className = 'light-text';
                messageP.textContent = notification.text;

                const dateSpan = document.createElement('span');
                dateSpan.className = 'notification-date';
                dateSpan.textContent = notification.date;

                notificationContent.appendChild(messageP);
                notificationContent.appendChild(dateSpan);
                notificationDiv.appendChild(notificationContent);

                notificationsContainer.appendChild(notificationDiv);
            });
        } catch (error) {
            console.error('Error fetching notifications: ', error);
        }
    }

    fetchNotifications();
});