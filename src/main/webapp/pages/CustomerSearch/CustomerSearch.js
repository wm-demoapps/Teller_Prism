/*
 * Use App.getDependency for Dependency Injection
 * eg: var DialogService = App.getDependency('DialogService');
 */

/* perform any action on widgets/variables within this block */
Page.onReady = function () {
    /*
     * variables can be accessed through 'Page.Variables' property here
     * e.g. to get dataSet in a staticVariable named 'loggedInUser' use following script
     * Page.Variables.loggedInUser.getData()
     *
     * widgets can be accessed through 'Page.Widgets' property here
     * e.g. to get value of text widget named 'username' use following script
     * 'Page.Widgets.username.datavalue'
     */
}; Page.svGetAccountDetailonSuccess = function (variable, data) {
    const transactionHistory = App.Variables.svTransactionHistory.dataSet || [];


    // Update data directly with 'balanceMovement' property
    data.forEach(item => {
        const latestTransaction = getLatestTransactionByAccountNumber(transactionHistory, item.accountNumber);
        item.balanceMovement = latestTransaction
            ? (latestTransaction.transactionType === 'debit' ? 'Decreased' : 'Increased')
            : 'Increased';
    });

    // Assign the updated data to stvAccountDetails
    Page.Variables.stvAccountDetails.dataSet = data;

};

function getLatestTransactionByAccountNumber(transactions, accountNumber) {

    // Filter transactions by the given account number
    var filteredTransactions = transactions.filter(transaction =>
        transaction.accountNumber === accountNumber
    );

    // If no transactions found, return null
    if (filteredTransactions.length === 0) {
        return null;
    }
    else {
        // Sort the filtered transactions by 'transactedAt' in descending order
        //filteredTransactions.sort((a, b) => new Date(b.transactedAt) - new Date(a.transactedAt));
        const sortedTransactions = [...filteredTransactions].sort((a, b) => {
            const timeA = new Date(a.transactedAt).getTime();
            const timeB = new Date(b.transactedAt).getTime();
            return timeB - timeA;
        });

        if (sortedTransactions.length) {
            // Return the latest transaction
            return sortedTransactions[0];
        } else {
            return null;
        }
    }
};

Page.getDetailsForm4_resetAction = function ($event) {
    Page.Widgets.getDetailsForm4.dataoutput.CustomerSearchDTO = {};

    const accountDetails = Page.Variables.svGetAccountDetail.dataSet;
    Page.Variables.stvAccountDetails.dataSet = filterAccounts(accountDetails);
};
Page.getDetailsForm4_saveAction = function ($event) {
    const accountDetails = Page.Variables.svGetAccountDetail.dataSet;
    Page.Variables.stvAccountDetails.dataSet = filterAccounts(accountDetails);
};
function filterAccounts(accountDetailsToFilter) {

    const customerSearchDTO = Page.Widgets.getDetailsForm4.dataoutput.CustomerSearchDTO;

    const filteredData = accountDetailsToFilter.filter(item => {
        return (
            (!customerSearchDTO.firstName || item.firstName?.toLowerCase().includes(customerSearchDTO.firstName.toLowerCase())) &&
            (!customerSearchDTO.lastName || item.lastName?.toLowerCase().includes(customerSearchDTO.lastName.toLowerCase())) &&
            (!customerSearchDTO.status || item.accountStatus === customerSearchDTO.status) &&
            (!customerSearchDTO.type || item.accountType === customerSearchDTO.type) &&
            (!customerSearchDTO.activatedFrom || item.activatedFrom === customerSearchDTO.activatedFrom) &&
            (!customerSearchDTO.activateTo || item.activateTo === customerSearchDTO.activateTo) &&
            (!customerSearchDTO.branchId || item.accountBranchName === customerSearchDTO.branchId)
        );
    });

    return filteredData;
}

Page.stvAccountDetailsTable1_customRowAction = function ($event, row) {
    App.Actions.goToPage_addDepositAccount.invoke();
}; Page.svGetAccountDetailonError = function (variable, data) {

    // Update data directly with 'balanceMovement' property
    data.forEach(item => {
        const latestTransaction = getLatestTransactionByAccountNumber(transactionHistory, item.accountNumber);
        item.balanceMovement = latestTransaction
            ? (latestTransaction.transactionType === 'debit' ? 'Decreased' : 'Increased')
            : 'Increased';
    });

    // Assign the updated data to stvAccountDetails
    Page.Variables.stvAccountDetails.dataSet = data;
};
Page.detailsNavigate = function () {

    App.Actions.goToPage_CustomerDetails.navigate();
};
Page.stvAccountDetailsTable1Rowselect = function ($event, widget, row) {


};
