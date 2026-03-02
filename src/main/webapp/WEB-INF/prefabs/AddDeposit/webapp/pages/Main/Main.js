/*
 * Use App.getDependency for Dependency Injection
 * eg: var DialogService = App.getDependency('DialogService');
 */

/*
 * This function will be invoked when any of this prefab's property is changed
 * @key: property name
 * @newVal: new value of the property
 * @oldVal: old value of the property
 */
Prefab.onPropertyChange = function (key, newVal, oldVal) {
    /*
    switch (key) {
        case "prop1":
            // do something with newVal for property 'prop1'
            break;
        case "prop2":
            // do something with newVal for property 'prop2'
            break;
    }
    */
};

Prefab.onReady = function () {
    // this method will be triggered post initialization of the prefab.
};


Prefab.wizardstep1Next = function (widget, currentStep, stepIndex) {
    // debugger;
    // Prefab.Variables.svGetAccountByNumber.invoke();
};

Prefab.svGetAccountByNumberonSuccess = function (variable, data) {
    debugger;
    Prefab.updateaccountid = data.id;
};

Prefab.wizard1Done = function (widget, steps) {
    debugger;

    // Prefab.accountId = Prefab.getIdByAccountNumber(Prefab.Widgets.stvAccountUpdateForm1.dataoutput.accountNumber);

    Prefab.Variables.svEditAccountDetails.invoke();
    Prefab.Variables.svcreateNewDepositAccount.create.invoke();


};

Prefab.svEditAccountDetailsonSuccess = function (variable, data) {
    debugger;
};

Prefab.svGetAccountNumbersonSuccess = function (variable, data) {
    debugger;

    // Prefab.tempAllAccounts = data;
};

// Prefab.getIdByAccountNumber = function (accountNumber) {
//     const entry = Prefab.tempAllAccounts.find(item => item.accountNumber == accountNumber);
//     return entry ? entry.id : null; // Returns ID or null if not found
// }
// Prefab.wizard1Done1 = function (widget, steps) {
//     debugger;
//     if (App.Actions.goToPage_customerDetails) {
//         App.Actions.goToPage_customerDetails.invoke();
//     }
// };

Prefab.svcreateNewDepositAccountonSuccess = function (variable, data) {
    debugger;
    Prefab.Actions.depositSuccessToaster.invoke();
    Prefab.Actions.timerAction1.invoke();
};
Prefab.wizard1Cancel = function (widget, steps) {
    debugger;

    //App.Actions["goToPage_" + Prefab.landingpage].invoke();

    if (App.Actions["goToPage_" + Prefab.landingpage]) {
        // App.Actions.goToPage_CustomerSearch.invoke();
        App.Actions["goToPage_" + Prefab.landingpage].invoke();
    }
};

Prefab.timerAction1onTimerFire = function (variable, data) {
    if (App.Actions["goToPage_" + Prefab.landingpage]) {
        // App.Actions.goToPage_CustomerSearch.invoke();
        App.Actions["goToPage_" + Prefab.landingpage].invoke();
    }
};

Prefab.calculateMaturityAmount = function (monthlyDeposit, annualRate, startDate, maturityDate) {
    // Convert the annual rate from percentage to a decimal and then to a monthly rate
    const monthlyRate = (annualRate / 100) / 12;

    // Calculate the difference in time between the two dates in months
    const start = new Date(startDate);
    const end = new Date(maturityDate);
    const timeDifferenceInMonths = (end.getFullYear() - start.getFullYear()) * 12 + (end.getMonth() - start.getMonth());

    // Calculate the maturity amount using the future value of a series formula
    Prefab.Widgets.stvAddDepositObjectForm1.formWidgets.maturityAmount.datavalue = (monthlyDeposit * ((Math.pow((1 + monthlyRate), timeDifferenceInMonths) - 1) / monthlyRate)).toFixed(2);
}

Prefab.maturedAtChange = function ($event, widget, newVal, oldVal) {
    debugger;
    if (Prefab.Widgets.stvAddDepositObjectForm1.formWidgets.depositedAt.datavalue && Prefab.Widgets.stvAddDepositObjectForm1.formWidgets.maturedAt.datavalue && Prefab.Widgets.stvAddDepositObjectForm1.formWidgets.rateOfInterest.datavalue && Prefab.Widgets.stvAddDepositObjectForm1.formWidgets.termDeposit.datavalue) {
        Prefab.calculateMaturityAmount(Prefab.Widgets.stvAddDepositObjectForm1.formWidgets.termDeposit.datavalue, Prefab.Widgets.stvAddDepositObjectForm1.formWidgets.rateOfInterest.datavalue, Prefab.Widgets.stvAddDepositObjectForm1.formWidgets.depositedAt.datavalue, Prefab.Widgets.stvAddDepositObjectForm1.formWidgets.maturedAt.datavalue)
    }
};
Prefab.rateOfInterestChange = function ($event, widget, newVal, oldVal) {
    if (Prefab.Widgets.stvAddDepositObjectForm1.formWidgets.depositedAt.datavalue && Prefab.Widgets.stvAddDepositObjectForm1.formWidgets.maturedAt.datavalue && Prefab.Widgets.stvAddDepositObjectForm1.formWidgets.rateOfInterest.datavalue && Prefab.Widgets.stvAddDepositObjectForm1.formWidgets.termDeposit.datavalue) {
        Prefab.calculateMaturityAmount(Prefab.Widgets.stvAddDepositObjectForm1.formWidgets.termDeposit.datavalue, Prefab.Widgets.stvAddDepositObjectForm1.formWidgets.rateOfInterest.datavalue, Prefab.Widgets.stvAddDepositObjectForm1.formWidgets.depositedAt.datavalue, Prefab.Widgets.stvAddDepositObjectForm1.formWidgets.maturedAt.datavalue)
    }
};
Prefab.termDepositChange = function ($event, widget, newVal, oldVal) {
    if (Prefab.Widgets.stvAddDepositObjectForm1.formWidgets.depositedAt.datavalue && Prefab.Widgets.stvAddDepositObjectForm1.formWidgets.maturedAt.datavalue && Prefab.Widgets.stvAddDepositObjectForm1.formWidgets.rateOfInterest.datavalue && Prefab.Widgets.stvAddDepositObjectForm1.formWidgets.termDeposit.datavalue) {
        Prefab.calculateMaturityAmount(Prefab.Widgets.stvAddDepositObjectForm1.formWidgets.termDeposit.datavalue, Prefab.Widgets.stvAddDepositObjectForm1.formWidgets.rateOfInterest.datavalue, Prefab.Widgets.stvAddDepositObjectForm1.formWidgets.depositedAt.datavalue, Prefab.Widgets.stvAddDepositObjectForm1.formWidgets.maturedAt.datavalue)
    }
};
