document.addEventListener('DOMContentLoaded', async () => {
    const accordionContainer = document.getElementById('accordion-container'); // Container for accordions
    const formTemplates = [ // List of form templates
        'form-template-1',
        'form-template-2',
        'form-template-5',
        'form-template-6',
        'form-template-7',
        'form-template-8'
    ];

    let applications = []; // Array to store applications

    // Fetch the applications from the server
    try {
        const response = await fetch('./api/admin/forms', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/x-www-form-urlencoded'
            },
            body: `how=${encodeURIComponent(10)}`
        });
        console.log('Response status:', response.status);
        if (response.ok) {
            const result = await response.json();
            console.log('Response data:', result);
            result.forEach(employment => {
                applications.push(employment); // Add each employment to the applications array
            });
        }
    } catch (error) {
        console.error('Error:', error);
        alert('Login failed: ' + error.message);
    }

    let comments = {}; // Object to store comments

    let currentFilter = 'All'; // Default filter
    let currentSortOrder = 'Ascending'; // Default sort order

    // Update progress bar for the given template
    function updateProgressBar(templateId) {
        const currentTemplateIndex = formTemplates.indexOf(templateId) + 1;
        const totalTemplates = formTemplates.length;
        const progressPercentage = ((currentTemplateIndex / totalTemplates) * 100).toFixed(0);

        const progressBar = document.getElementById(`progress-bar-${currentTemplateIndex}`);
        if (progressBar) progressBar.style.width = progressPercentage + '%';

        const progressText = document.getElementById(`progress-text-${currentTemplateIndex}`);
        if (progressText) progressText.textContent = progressPercentage + '% Complete';
    }

    // Add an accordion to the container
    function addAccordion(submissionDate, status, application) {
        const accordion = document.createElement('div');
        accordion.className = 'accordion';
        accordion.dataset.status = status;
        accordion.dataset.date = submissionDate;

        const accordionHeader = document.createElement('div');
        accordionHeader.className = 'accordion-header';
        accordion.appendChild(accordionHeader);

        const headerLeft = document.createElement('div');
        const headerRight = document.createElement('div');
        headerLeft.className = 'header-left';
        headerRight.className = 'header-right';
        accordionHeader.appendChild(headerLeft);
        accordionHeader.appendChild(headerRight);

        const formStatus = document.createElement('div');
        formStatus.className = 'status';
        formStatus.textContent = `Status: ${status}`;
        headerLeft.appendChild(formStatus);

        const submissionDateElem = document.createElement('div');
        submissionDateElem.className = 'date';
        submissionDateElem.textContent = `Submitted ${submissionDate}`;
        headerRight.appendChild(submissionDateElem);

        const arrow = document.createElement('div');
        arrow.className = 'arrow';
        arrow.innerHTML = '&#9662;'; // downward arrow
        headerRight.appendChild(arrow);

        const accordionContentWrapper = document.createElement('div');
        accordionContentWrapper.className = 'accordion-content-wrapper';
        accordion.appendChild(accordionContentWrapper);

        const accordionContent = document.createElement('div');
        accordionContent.className = 'accordion-content';
        accordionContentWrapper.appendChild(accordionContent);

        loadTemplateContent('form-template-1', accordionContent, application);

        accordionHeader.addEventListener('click', () => {
            // when one accordion open, close others
            document.querySelectorAll('.accordion').forEach(acc => {
                if (acc !== accordion) {
                    acc.classList.remove('active');
                }
            });

            // toggle accordion
            accordion.classList.toggle('active');
        });

        accordionContainer.appendChild(accordion);
    }

    // Check if there are any comments in the textareas
    function checkForComments() {
        return Array.from(document.querySelectorAll('.textarea-large')).some(textarea => textarea.value.trim() !== '');
    }

    // Load content for the given template
    function loadTemplateContent(templateId, container, application) {
        const template = document.getElementById(templateId).content.cloneNode(true);
        container.innerHTML = '';
        container.appendChild(template);

        updateProgressBar(templateId);

        // Populate form fields with application data
        if (application) {

            const tradeNameInput = container.querySelector('#trade-name-1');
            if (tradeNameInput) tradeNameInput.value = application.busnises || '';

            const streetNameInput = container.querySelector('#business-street-name-1');
            if (streetNameInput) streetNameInput.value = application.street || '';

            const houseNumberInput = container.querySelector('#business-house-number-1');
            if (houseNumberInput) houseNumberInput.value = application.housenum || '';

            const suffixInput = container.querySelector('#business-suffix-1');
            if (suffixInput) suffixInput.value = application.addressuffix || '';

            const postcodeInput = container.querySelector('#business-postcode-1');
            if (postcodeInput) postcodeInput.value = application.postcode || '';

            const cityInput = container.querySelector('#business-city-1');
            if (cityInput) cityInput.value = application.city || '';

            const startDateInput = container.querySelector('#company-start-date-1');
            if (startDateInput) startDateInput.value = application.startdate || '';

            const phoneNumberInput = container.querySelector('#company-phone-number-1');
            if (phoneNumberInput) phoneNumberInput.value = application.companyphone || '';

            const websiteInput = container.querySelector('#company-website-1');
            if (websiteInput) websiteInput.value = application.website || '';
            // EntrepreneurForm fields
            const entrepreneurNameInput = container.querySelector('#name-2');
            if (entrepreneurNameInput) entrepreneurNameInput.value = application.entrepreneurName || '';

            const entrepreneurStreetNameInput = container.querySelector('#street-name-2');
            if (entrepreneurStreetNameInput) entrepreneurStreetNameInput.value = application.entrepreneurStreetName || '';

            const entrepreneurHouseNumInput = container.querySelector('#house-number-2');
            if (entrepreneurHouseNumInput) entrepreneurHouseNumInput.value = application.entrepreneurHouseNum || '';

            const entrepreneurSuffixInput = container.querySelector('#suffix-2');
            if (entrepreneurSuffixInput) entrepreneurSuffixInput.value = application.entrepreneurSuffix || '';

            const entrepreneurPostCodeInput = container.querySelector('#postcode-2');
            if (entrepreneurPostCodeInput) entrepreneurPostCodeInput.value = application.entrepreneurPostCode || '';

            const entrepreneurCityInput = container.querySelector('#city-2');
            if (entrepreneurCityInput) entrepreneurCityInput.value = application.entrepreneurCity || '';

            const entrepreneurBirthDateInput = container.querySelector('#dob-2');
            if (entrepreneurBirthDateInput) entrepreneurBirthDateInput.value = application.entrepreneurBirthDate || '';

            const entrepreneurPhoneNumberInput = container.querySelector('#telephone-number-2');
            if (entrepreneurPhoneNumberInput) entrepreneurPhoneNumberInput.value = application.entrepreneurPhoneNumber || '';
// PartnerDetailsForm fields
            const partner1NameInput = container.querySelector('#partner1-name-3');
            if (partner1NameInput) partner1NameInput.value = application.partnerName || '';

            const partner1StreetNameInput = container.querySelector('#street-name-3');
            if (partner1StreetNameInput) partner1StreetNameInput.value = application.partnerStreetName || '';

            const partner1HouseNumInput = container.querySelector('#house-number-3');
            if (partner1HouseNumInput) partner1HouseNumInput.value = application.partnerHouseNum || '';

            const partner1SuffixInput = container.querySelector('#suffix-3');
            if (partner1SuffixInput) partner1SuffixInput.value = application.partnerSuffix || '';

            const partner1PostCodeInput = container.querySelector('#postcode-3');
            if (partner1PostCodeInput) partner1PostCodeInput.value = application.partnerPostCode || '';

            const partner1CityInput = container.querySelector('#city-3');
            if (partner1CityInput) partner1CityInput.value = application.partnerCity || '';

            const partner1PhoneNumberInput = container.querySelector('#telephone-number-3');
            if (partner1PhoneNumberInput) partner1PhoneNumberInput.value = application.partnerPhoneNumber || '';

            const partner1BirthDateInput = container.querySelector('#dob-3');
            if (partner1BirthDateInput) partner1BirthDateInput.value = application.partnerBirthDate || '';

            const partner1BsnInput = container.querySelector('#bsn-3');
            if (partner1BsnInput) partner1BsnInput.value = application.partnerBsn || '';

            const partner2NameInput = container.querySelector('#partner2-name-3');
            if (partner2NameInput) partner2NameInput.value = application.partner2Name || '';

            const partner2StreetNameInput = container.querySelector('#street-name-3-2');
            if (partner2StreetNameInput) partner2StreetNameInput.value = application.partner2StreetName || '';

            const partner2HouseNumInput = container.querySelector('#house-number-3-2');
            if (partner2HouseNumInput) partner2HouseNumInput.value = application.partner2HouseNum || '';

            const partner2SuffixInput = container.querySelector('#suffix-3-2');
            if (partner2SuffixInput) partner2SuffixInput.value = application.partner2Suffix || '';

            const partner2PostCodeInput = container.querySelector('#postcode-3-2');
            if (partner2PostCodeInput) partner2PostCodeInput.value = application.partner2PostCode || '';

            const partner2CityInput = container.querySelector('#city-3-2');
            if (partner2CityInput) partner2CityInput.value = application.partner2City || '';

            const partner2PhoneNumberInput = container.querySelector('#telephone-number-3-2');
            if (partner2PhoneNumberInput) partner2PhoneNumberInput.value = application.partner2PhoneNumber || '';

            const partner2BirthDateInput = container.querySelector('#dob-3-2');
            if (partner2BirthDateInput) partner2BirthDateInput.value = application.partner2BirthDate || '';

            const partner2BsnInput = container.querySelector('#bsn-3-2');
            if (partner2BsnInput) partner2BsnInput.value = application.partner2Bsn || '';
// TaxAdvisorForm fields
            const taxAdvisorNameInput = container.querySelector('#name-4');
            if (taxAdvisorNameInput) taxAdvisorNameInput.value = application.taxAdvisorName || '';

            const taxAdvisorContactNameInput = container.querySelector('#contact-name-4');
            if (taxAdvisorContactNameInput) taxAdvisorContactNameInput.value = application.taxAdvisorContactName || '';

            const taxAdvisorStreetNameInput = container.querySelector('#street-name-4');
            if (taxAdvisorStreetNameInput) taxAdvisorStreetNameInput.value = application.taxAdvisorStreetName || '';

            const taxAdvisorHouseNumberInput = container.querySelector('#house-number-4');
            if (taxAdvisorHouseNumberInput) taxAdvisorHouseNumberInput.value = application.taxAdvisorHouseNumber || '';

            const taxAdvisorSuffixInput = container.querySelector('#suffix-4');
            if (taxAdvisorSuffixInput) taxAdvisorSuffixInput.value = application.taxAdvisorSuffix || '';

            const taxAdvisorPostCodeInput = container.querySelector('#postcode-4');
            if (taxAdvisorPostCodeInput) taxAdvisorPostCodeInput.value = application.taxAdvisorPostalCode || '';

            const taxAdvisorCityInput = container.querySelector('#city-4');
            if (taxAdvisorCityInput) taxAdvisorCityInput.value = application.taxAdvisorCity || '';

            const taxAdvisorPhoneNumberInput = container.querySelector('#telephone-number-4');
            if (taxAdvisorPhoneNumberInput) taxAdvisorPhoneNumberInput.value = application.taxAdvisorPhoneNumber || '';

            const taxAdvisorRegNumberInput = container.querySelector('#tax-consultant-registration-number-4');
            if (taxAdvisorRegNumberInput) taxAdvisorRegNumberInput.value = application.taxAdvisorRegNumber || '';

            // PreviousHistoryForm fields
            const newlyEstablishedYesInput_5 = container.querySelector('#newly-established-yes');
            const newlyEstablishedNoInput_5 = container.querySelector('#newly-established-no');
            if (application.newlyEstablished === 'yes') {
                newlyEstablishedYesInput_5.checked = true;
                newlyEstablishedNoInput_5.checked = false;
            } else if (application.newlyEstablished === 'no') {
                newlyEstablishedYesInput_5.checked = false;
                newlyEstablishedNoInput_5.checked = true;
            }

            const company1NameInput_5 = container.querySelector('#company1-name');
            if (company1NameInput_5) company1NameInput_5.value = application.company1Name || '';

            const streetNameInput_5 = container.querySelector('#street-name');
            if (streetNameInput_5) streetNameInput_5.value = application.streetName || '';

            const houseNumberInput_5 = container.querySelector('#house-number');
            if (houseNumberInput_5) houseNumberInput_5.value = application.houseNumber || '';

            const suffixInput_5 = container.querySelector('#suffix');
            if (suffixInput_5) suffixInput_5.value = application.suffix || '';

            const postcodeInput_5 = container.querySelector('#postcode');
            if (postcodeInput_5) postcodeInput_5.value = application.postcode || '';

            const cityInput_5 = container.querySelector('#city');
            if (cityInput_5) cityInput_5.value = application.city || '';

            const vatIdInput_5 = container.querySelector('#vat-id');
            if (vatIdInput_5) vatIdInput_5.value = application.vatId || '';

            const payrollTaxNumberInput_5 = container.querySelector('#payroll-tax-number');
            if (payrollTaxNumberInput_5) payrollTaxNumberInput_5.value = application.payrollTaxNumber || '';

            const companyExistYesInput_5 = container.querySelector('#company-exist-yes');
            const companyExistNoInput_5 = container.querySelector('#company-exist-no');
            if (application.companyExist === 'yes') {
                companyExistYesInput_5.checked = true;
                companyExistNoInput_5.checked = false;
            } else if (application.companyExist === 'no') {
                companyExistYesInput_5.checked = false;
                companyExistNoInput_5.checked = true;
            }
// NatureOfTheCompanyForm fields
            const activitiesInput_6 = container.querySelector('#activities-6');
            if (activitiesInput_6) activitiesInput_6.value = application.natureDescription || '';

            // const supplyEuYesInput_7 = container.querySelector('#supply-eu-yes-7');
            // const supplyEuNoInput_7 = container.querySelector('#supply-eu-no-7');
            // if (application.supplyToEU === 'yes') {
            //     supplyEuYesInput_7.checked = true;
            //     supplyEuNoInput_7.checked = false;
            // } else if (application.supplyToEU === 'no') {
            //     supplyEuYesInput_7.checked = false;
            //     supplyEuNoInput_7.checked = true;
            // }
            //
            // const clientsInput_7 = container.querySelector('#clients-7');
            // if (clientsInput_7) clientsInput_7.value = application.clients || '';
            //
            // const vatAddressBusinessInput_7 = container.querySelector('#vat-address-business-7');
            // const vatAddressTaxAdviserInput_7 = container.querySelector('#vat-address-tax-adviser-7');
            // const vatAddressOtherInput_7 = container.querySelector('#vat-address-other-7');
            // if (application.vatAddress === 'business') {
            //     vatAddressBusinessInput_7.checked = true;
            //     vatAddressTaxAdviserInput_7.checked = false;
            //     vatAddressOtherInput_7.checked = false;
            // } else if (application.vatAddress === 'tax-adviser') {
            //     vatAddressBusinessInput_7.checked = false;
            //     vatAddressTaxAdviserInput_7.checked = true;
            //     vatAddressOtherInput_7.checked = false;
            // } else if (application.vatAddress === 'other') {
            //     vatAddressBusinessInput_7.checked = false;
            //     vatAddressTaxAdviserInput_7.checked = false;
            //     vatAddressOtherInput_7.checked = true;
            // }

            const streetNameInput_7 = container.querySelector('#street-name-7');
            if (streetNameInput_7) streetNameInput_7.value = application.vatStreetName || '';

            const houseNumberInput_7 = container.querySelector('#house-number-7');
            if (houseNumberInput_7) houseNumberInput_7.value = application.vatHouseNumber || '';

            const suffixInput_7 = container.querySelector('#suffix-7');
            if (suffixInput_7) suffixInput_7.value = application.vatSuffix || '';

            const postcodeInput_7 = container.querySelector('#postcode-7');
            if (postcodeInput_7) postcodeInput_7.value = application.vatPostalCode || '';

            const cityInput_7 = container.querySelector('#city-7');
            if (cityInput_7) cityInput_7.value = application.vatCity || '';

            const initialsNameInput_8 = container.querySelector('#initials-name-8');
            if (initialsNameInput_8) initialsNameInput_8.value = application.entrepreneurName || '';

            const streetNameInput_8 = container.querySelector('#street-name-8');
            if (streetNameInput_8) streetNameInput_8.value = application.street || '';

            const houseNumberInput_8 = container.querySelector('#house-number-8');
            if (houseNumberInput_8) houseNumberInput_8.value = application.housenum || '';

            const suffixInput_8 = container.querySelector('#suffix-8');
            if (suffixInput_8) suffixInput_8.value = application.addressuffix || '';

            const postcodeInput_8 = container.querySelector('#postcode-8');
            if (postcodeInput_8) postcodeInput_8.value = application.postcode || '';

            const cityInput_8 = container.querySelector('#city-8');
            if (cityInput_8) cityInput_8.value = application.city || '';

            const telephoneNumberInput_8 = container.querySelector('#telephone-number-8');
            if (telephoneNumberInput_8) telephoneNumberInput_8.value = application.companyphone || '';

            const dobInput_8 = container.querySelector('#dob-8');
            if (dobInput_8) dobInput_8.value = application.entrepreneurBirthDate || '';

            const signatureInput_8 = container.querySelector('#signature-8');
            if (signatureInput_8) signatureInput_8.value = application.signatureData || '';



            if (application.legalForm) {
                const legalFormCheckbox = container.querySelector(`#legal-form-${application.legalForm.toLowerCase().replace(/ /g, '-')}-1`);
                if (legalFormCheckbox) {
                    legalFormCheckbox.checked = true;
                }
            }
        }

        const inputs = container.querySelectorAll('input:not([type="checkbox"]), textarea:not(.textarea-large)');
        inputs.forEach(input => {
            input.readOnly = true;
            input.addEventListener('click', () => {
                input.classList.toggle('selected');
            });
        });

        const checkboxes = container.querySelectorAll('input[type="checkbox"]');
        checkboxes.forEach(checkbox => {
            checkbox.addEventListener('click', (e) => {
                e.preventDefault(); // Prevent checkbox selection
                checkbox.classList.toggle('selected');
            });
        });

        const commentBox = container.querySelector('.textarea-large');
        const leaveCommentButton = container.querySelector('.leave-comment');

        commentBox.style.border = '2px solid black';

        leaveCommentButton.addEventListener('click', () => {
            if (commentBox.disabled) {
                commentBox.disabled = false;
                commentBox.style.border = '2px solid black';

                leaveCommentButton.textContent = 'Save Comment';

            } else {
                commentBox.disabled = true;
                commentBox.style.border = '1px solid #ccc';
                const commentTextarea = document.getElementById('comment');
                const commentContent = commentTextarea.value;
                try {
                    fetch('./api/admin/comment', {
                        method: 'POST',
                        headers: {
                            'Content-Type': 'application/x-www-form-urlencoded'
                        },
                        body: `formid=${encodeURIComponent(application.formid)}&text=${encodeURIComponent(commentContent)}`
                    });
                } catch (error) {
                    console.error('Error:', error);
                }
                leaveCommentButton.textContent = 'Comment Saved';
            }
        });


        const nextButton = container.querySelector('.btn-right');
        nextButton.addEventListener('click', () => {
            const currentTemplateIndex = formTemplates.indexOf(templateId);
            const nextTemplateIndex = currentTemplateIndex + 1;
            if (nextTemplateIndex < formTemplates.length) {
                loadTemplateContent(formTemplates[nextTemplateIndex], container, application);
            }
        });

        const previousButton = container.querySelector('.button-container .btn-left:not(.leave-comment)');
        previousButton.addEventListener('click', () => {
            const currentTemplateIndex = formTemplates.indexOf(templateId);
            const previousTemplateIndex = currentTemplateIndex - 1;
            if (previousTemplateIndex >= 0) {
                loadTemplateContent(formTemplates[previousTemplateIndex], container, application);
            }
        });

        if (templateId === 'form-template-8') {
            const lastNextButton = container.querySelector('.btn-right');
            lastNextButton.textContent = checkForComments() ? 'Send to review' : 'Accept form';
            document.getElementById("submit-btn").addEventListener("click", async function () {
                console.log(document.getElementById('submit-btn').textContent);
                if (document.getElementById("submit-btn").textContent === "Accept form") {
                    console.log(application.email)
                    try {
                        const response = await fetch('./api/admin/approved', {
                            method: 'POST',
                            headers: {
                                'Content-Type': 'application/x-www-form-urlencoded'
                            },
                            body: `email=${encodeURIComponent(application.email)}`
                        });
                        console.log('Response status:', response.status);
                        if (response.ok) {
                            console.alert('Approved');
                            console.log("approved");
                        }
                    } catch (error) {
                        console.error('Error:', error);
                    }
                }
            });

        }
    }

    // Render the accordions based on the applications
    function renderAccordions() {
        accordionContainer.innerHTML = '';
        let filteredApplications = applications;

        // filter
        if (currentFilter !== 'All') {
            filteredApplications = applications.filter(app => app.approved === currentFilter);
        }

        //sort
        filteredApplications.sort((a, b) => {
            if (currentSortOrder === 'Ascending') {
                return new Date(a.sumbitdate) - new Date(b.sumbitdate);
            } else {
                return new Date(b.sumbitdate) - new Date(a.sumbitdate);
            }
        });

        filteredApplications.forEach(app => {
            addAccordion(app.sumbitdate, app.approved, app);
        });
    }

    // dont show selected item in filters, sort, in dropdown
    function refreshDropdowns() {
        const sortItems = document.querySelectorAll('#sort-dropdown a');
        const filterItems = document.querySelectorAll('#filter-dropdown a');

        sortItems.forEach(item => {
            if (item.getAttribute('data-sort') === currentSortOrder) {
                item.style.display = 'none';
            } else {
                item.style.display = 'block';
            }
        });

        filterItems.forEach(item => {
            if (item.getAttribute('data-filter') === currentFilter) {
                item.style.display = 'none';
            } else {
                item.style.display = 'block';
            }
        });
    }

    // sort click
    document.querySelectorAll('#sort-dropdown a').forEach(item => {
        item.addEventListener('click', () => {
            currentSortOrder = item.getAttribute('data-sort');
            renderAccordions();
            refreshDropdowns();
        });
    });

    // filter click
    document.querySelectorAll('#filter-dropdown a').forEach(item => {
        item.addEventListener('click', () => {
            currentFilter = item.getAttribute('data-filter');
            renderAccordions();
            refreshDropdowns();
        });
    });

    // Initial rendering
    renderAccordions();
    refreshDropdowns();


    document.getElementById("search-bttn").addEventListener("click", async function () {
        const searchInput = document.getElementById("search-input").value;

        try {
            const response = await fetch('./api/admin/specific', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/x-www-form-urlencoded'
                },
                body: `email=${encodeURIComponent(searchInput)}`
            });
            console.log('Response status:', response.status);
            if (response.ok) {

                const result = await response.json();
                console.log('Response data:', result);
                applications.splice(0,applications.length)
                result.forEach(employment => {
                    applications.push(employment); // Add each employment to the applications array
                });
            }
        } catch (error) {
            console.error('Error:', error);
            alert('Login failed: ' + error.message);
        }
    })


    });
