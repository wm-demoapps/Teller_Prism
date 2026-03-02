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
};
Page.isViewDetails = false;

Page.anchor1Click = function ($event, widget, item, currentItemWidgets) {
    Page.selectedlistitem = item;

    Page.isViewDetails = true;
};
Page.breadcrumb1Beforenavigate = function (widget, $item) {
    Page.isViewDetails = false;

};


Page.timeToMaturity = function (argDate) {
    const today = new Date();
    const future = new Date(argDate.maturedAt);

    // Calculate the difference in milliseconds
    const diffTime = future - today;

    // Convert milliseconds to days
    const diffDays = Math.floor(diffTime / (1000 * 60 * 60 * 24));

    // Calculate years, months, and days
    const years = Math.floor(diffDays / 365);
    const months = Math.floor((diffDays % 365) / 30);
    const days = diffDays % 30;

    return `${years}Y ${months}M ${days}D`;

};
Page.svDepositAccountsonSuccess = function (variable, data) {

    const newKey = 'timeToMaturity';

    // Iterate through the array and add the new key-value pair
    data.forEach(item => {
        var newValue = Page.timeToMaturity(item);
        item[newKey] = newValue;
    });

    Page.Variables.svDepositAccounts.dataSet = data.filter(x => x.account.customerId == Page.pageParams.custID)

}; Page.svTransactionHistoryPageonSuccess = function (variable, data) {

    var newArray = data.map(({
        accountNumber,
        amount,
        status,
        totalAmount,
        transactedAt,
        transactionType
    }) => ({
        accountNumber,
        amount,
        status,
        totalAmount,
        transactedAt,
        transactionType
    }));

    function formatTransactionDate(transactedAt) {
        var date = new Date(transactedAt);
        var options = { month: 'short', day: 'numeric', year: 'numeric' };
        var formattedDate = date.toLocaleDateString('en-US', options);
        var [month, day, year] = formattedDate.split(' ');
        return `${month} ${day} ${year}`;
    }

    newArray = newArray.map(transaction => {
        return {
            ...transaction, // Copy existing properties
            formattedTransactedAt: formatTransactionDate(transaction.transactedAt) // Add new key with formatted date
        };
    });

    Page.Variables.stvAccountTransactionHistory.dataSet = newArray.filter(x => x.accountNumber == Page.pageParams.accNumber);

    function filterTransactions(transactions, duration) {
        // Parse the duration input
        var months = parseInt(duration.dataValue);
        var cutoffDate = new Date();
        cutoffDate.setMonth(cutoffDate.getMonth() - months);

        // Filter transactions based on transactedAt date
        return transactions.filter(transaction => {
            var transactionDate = new Date(transaction.transactedAt);
            return transactionDate >= cutoffDate;
        });
    }

    var inputDuration = Page.Widgets.switch1.datavalue;
    Page.Variables.stvAccountTransactionHistory.dataSet = filterTransactions(Page.Variables.stvAccountTransactionHistory.dataSet, inputDuration);

};
Page.svGetByCustomerIDonSuccess = function (variable, data) {

}; Page.svgetByAccountNumberonSuccess = function (variable, data) {

    data = data[0];
    Page.Variables.svgetByAccountNumber.dataSet = data;
};
Page.switch1Change = function ($event, widget, newVal, oldVal) {
    Page.Variables.svTransactionHistoryPage.invoke();
};
Page.chart1Beforerender = function (widget, chartInstance) {
    var svg = d3.select('svg');
    svg.append("linearGradient")
        .attr("id", "temperature-gradient")
        .attr("gradientUnits", "userSpaceOnUse")
        .attr("x1", 445).attr("y1", 55.5)
        .attr("x2", 445).attr("y2", 207.5)
        .selectAll("stop")
        .data([{
            offset: "0%",
            color: "var(--wm-color-primary)"
        },
        {
            offset: "100%",
            color: "#fff"
        }
        ])
        .enter().append("stop")
        .attr("offset", function (d) {
            return d.offset;
        })
        .attr("stop-color", function (d) {
            return d.color;
        });
};
