document.addEventListener("DOMContentLoaded", function() {
  console.log("DOM fully loaded and parsed");
  fetch('navbar.html')
      .then(response => {
        if (!response.ok) {
          throw new Error('Network response was not ok');
        }
        return response.text();
      })
      .then(data => {
        document.getElementById('navbar-placeholder').innerHTML = data;

        // Determine if the current page is a staff page
        const currentPage = window.location.pathname.split('/').pop();
        const isStaffPage = currentPage === "staff-view.html" || currentPage === "login-admin.html" || currentPage === "staff-profile-settings.html";

        // Initialize navbar based on login status and page type
        const userLog = sessionStorage.getItem('logg');
        const adminLog = sessionStorage.getItem('adminlog');
        const loggedIn = isStaffPage ? adminLog !== null : userLog !== null;

        updateNavbar(loggedIn, isStaffPage);
        if (userLog){
          checkApprove(userLog)
        }
        // Attach event listeners
        attachEventListeners(isStaffPage, loggedIn);

        if (loggedIn) {
          const email = isStaffPage ? adminLog : userLog;
          updateNavbarNotificationIndicator(email);
        }
        console.log("Fetched navbar.html successfully");
      })
      .catch(error => {
        console.error('Error fetching navbar.html:', error);
      });

  async function checkApprove(email) {
    try {
      const response = await fetch('./api/dashboard/approval', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/x-www-form-urlencoded'
        },
        body: `email=${encodeURIComponent(email)}`
      });

      console.log('Response status:', response.status);

      if (response.ok) {
        const result = await response.json();
        console.log("approved");
        console.log(result);

        if (result === true) {
          const companyFormLink = document.getElementById('company');
          companyFormLink.href = 'download-form.html';
        }
      } else {
        console.error('Request failed with status:', response.status);
      }
    } catch (error) {
      console.error('Error:', error);
    }
  }

});

async function updateNavbarNotificationIndicator(email) {
  if (!email) {
    return;
  }

  try {
    const response = await fetch(`./api/notifications/${encodeURIComponent(email)}`);
    const notifications = await response.json();

    const notificationCount = notifications.length;
    const navbarNotificationIndicator = document.getElementById('notification-count');

    if (notificationCount > 0) {
      navbarNotificationIndicator.textContent = notificationCount;
      navbarNotificationIndicator.style.display = 'inline-block';
    } else {
      navbarNotificationIndicator.style.display = 'none';
    }
  } catch (error) {
    console.error('Error fetching notifications:', error);
  }
}

// updateNavbarNotificationIndicator(email);

function updateNavbar(loggedIn, isStaffPage) {
  console.log("isLoggedIn:", loggedIn, "isStaffPage:", isStaffPage);

  const loginButton = document.querySelector('.login-button');
  const registerButton = document.querySelector('.register-button');
  const profileButton = document.querySelector('.profile-button');
  const navCenter = document.querySelector('.nav-center');

  if (isStaffPage) {

    if (navCenter) {
      navCenter.style.display = 'none'
    }

    // hide /show nav things based on who logged in
    if (loggedIn) {
      if (loginButton) loginButton.style.display = 'none';
      if (registerButton) registerButton.style.display = 'none';
      if (profileButton) {
        profileButton.style.display = 'inline-block';
        profileButton.href = "staff-profile-settings.html";
      }
    } else {
      if (loginButton) loginButton.style.display = 'inline-block';
      if (registerButton) registerButton.style.display = 'none';
      if (profileButton) profileButton.style.display = 'none';
    }
  } else {
    // For user pages, toggle based on login status
    if (loggedIn) {
      if (loginButton) loginButton.style.display = 'none';
      if (registerButton) registerButton.style.display = 'none';
      if (profileButton) {
        profileButton.style.display = 'inline-block';
        profileButton.href = "profileSettings.html";
      }
    } else {
      if (loginButton) loginButton.style.display = 'inline-block';
      if (registerButton) registerButton.style.display = 'inline-block';
      if (profileButton) profileButton.style.display = 'none';
    }
  }
}

function attachEventListeners(isStaffPage, loggedIn) {
  setupSmoothScroll('tax-filings-link', '#income-input-cont');
  setupSmoothScroll('tax-history-link', '#filings-history-cont');

  const brandLink = document.querySelector('.brand');
  if (brandLink) {
    brandLink.addEventListener('click', function(e) {
      e.preventDefault();

      if (isStaffPage) {
        if (loggedIn) {
          window.location.href = "staff-view.html";
        } else {
          window.location.href = "login-admin.html";
        }
      } else {
        window.location.href = "dashboard.html";
      }
    });
  }

  const loginButton = document.querySelector('.login-button');
  if (loginButton) {
    loginButton.addEventListener('click', function(e) {
      e.preventDefault();
      if (isStaffPage) {
        window.location.href = "login-admin.html";
      } else {
        window.location.href = "login-user.html";
      }
    });
  }

  const profileButton = document.querySelector('.profile-button');
  if (profileButton) {
    profileButton.addEventListener('click', function(e) {
      e.preventDefault();
      if (isStaffPage) {
        window.location.href = "staff-profile-settings.html";
      } else {
        window.location.href = "profileSettings.html";
      }
    });
  }
}

function setupSmoothScroll(linkId, targetSelector) {
  const link = document.getElementById(linkId);
  if (link) {
    link.addEventListener('click', function(e) {
      e.preventDefault();
      const currentPage = window.location.pathname.split('/').pop();
      if (currentPage !== 'dashboard.html') {
        // Navigate to dashboard and include a hash to identify the section
        window.location.href = `dashboard.html${targetSelector}`;
      } else {
        // Scroll to the section if already on the dashboard page
        const section = document.querySelector(targetSelector);
        if (section) {
          section.scrollIntoView({
            behavior: 'smooth',
            block: 'start'
          });
        }
      }
    });
  }
}
