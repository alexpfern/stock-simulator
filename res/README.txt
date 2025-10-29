For the text-based user interface, our program allows for the user to:
- examine the gain or loss of a stock over a specified period, provided that the stock exists, the stock was open on both of the provided days, and the start date occurred before the end date.
- examine the x-day moving average of a stock on a given date for a positive x-value, provided that the stock was open on the given date and there are x-1 prior dates on which the stock was open.
- examine which days in a given period were x-day crossovers for a valid stock and a positive x-value, provided that the stock was open on the two dates signifying the period, the start date occurred before the end date, and there are x-1 prior dates on which the stock was open for all dates within this period.
- create a new empty stock portfolio with a given name, provided that there is no existing portfolio with that name.
- buy shares of a stock in a portfolio on a given date, provided that there is an existing portfolio with the given name, the given stock was open on the given date, and the number of shares is a valid, positive integer, and the given date is after the dates of all the previous transactions for that stock.
- sell shares of a stock from a portfolio on a given date, provided that there is an existing portfolio with the given name, the given stock was open on the given date, the number of shares is a positive number, there are at least the given number of shares held in the portfolio on the given date, and the given date is after the dates of all the previous transactions for that stock.
- get the composition of a portfolio on a given date, meaning each contained stock and its respective shares on that date.
- get the distribution of a portfolio's value on a given date, meaning each contained stock and its respective value on that date.
- rebalance a portfolio on a given date so that the value distribution  matches the given percentages, given that all stocks in that portfolio on that date are open on that date and that the percentages are all positive and add up to 100%.
- save a portfolio as a file in a readable text format unique to our program.
- load a portfolio into the program from a file, provided that the file is in the proper text format that the program utilizes for saving files.
- generate a bar chart representing a portfolio's performance across a specified date range.
- get the value of a portfolio on a specific date, provided that there is an existing portfolio with the given name.

For the GUI version of our simulator, the user is allowed to:
- create a new empty stock portfolio with a given name, provided that there is no existing portfolio with that name.
- buy shares of a stock in a portfolio on a given date, provided that there is an existing portfolio with the given name, the given stock was open on the given date, and the number of shares is a valid, positive integer, and the given date is after the dates of all the previous transactions for that stock.
- sell shares of a stock from a portfolio on a given date, provided that there is an existing portfolio with the given name, the given stock was open on the given date, the number of shares is a positive number, there are at least the given number of shares held in the portfolio on the given date, and the given date is after the dates of all the previous transactions for that stock.
- get the composition of a portfolio on a given date, meaning each contained stock and its respective shares on that date.
- save a portfolio as a file in a readable text format unique to our program.
- load a portfolio into the program from a file, provided that the file is in the proper text format that the program utilizes for saving files.
- get the value of a portfolio on a specific date, provided that there is an existing portfolio with the given name.