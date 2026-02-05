const serverURL = "http://localhost:9090";

const getData = async (url) => {
  const res = await fetch(url);

  if (!res.ok) {
    throw new Error(`${res.status} ${res.statusText}`);
  }

  return res.json();
};

const login = async (accountNum, password) =>
  await getData(`${serverURL}/accounts/login/${accountNum}/${password}`);
const addRating = async (rating) => {
  const res = await fetch(`${serverURL}/ratings`, {
    method: "POST",
    body: JSON.stringify(rating),
    headers: { "content-type": "application/json" },
  });

  return res.json();
};

const addInquiry = async (inquiry) => {
  const res = await fetch(`${serverURL}/inquiriy`, {
    method: "POST",
    body: JSON.stringify(inquiry),
    headers: { "content-type": "application/json" },
  });

  if (!res.ok) {
    throw new Error(`${res.status} ${res.statusText}`);
  }

  return res.text();
};

const getExchangeRates = async () => {
  try {
    const res = await fetch(
      "https://api.frankfurter.app/latest?from=ILS&to=USD,EUR,GBP",
    );

    if (!res.ok) {
      throw new Error(`${res.status} ${res.statusText}`);
    }

    const data = await res.json();

    return {
      USD: data.rates.GBP,
      EUR: data.rates.GBP,
      GBP: data.rates.GBP,
    };
  } catch (error) {
    console.error("Failed to fetch exchange rates:", error);

    return {
      USD: 0.27,
      EUR: 0.25,
      GBP: 0.21,
    };
  }
};

const getTransactions = async (accountId) => {
  return await getData(`${serverURL}/transactions/${accountId}`);
};

const getMonthlyIncomeById = async (accountId) => {
  return await getDate(`${serverURL}/transactions/${accountId}/income`);
};

const getMonthlyOutcomeById = async (accountId) => {
  return await getDate(`${serverURL}/transactions/${accountId}/outcome`);
};

const getBranches = async () => {
  return await getData(`${serverURL}/branches`);
};

const getCategories = async () => {
  return await getData(`${serverURL}/categories`);
}

const postTransaction = async (fromAccountNum, amount, description, category, destAccountNum) => {
  try {
    const res = await fetch(`${serverURL}/transactions/${fromAccountNum}`, 
      {
        method: 'POST',
        body: JSON.stringify
        ({
          amount: amount,
          date: new Date(),
          description: description,
          category: category,
          toAccountNum: destAccountNum
        }),
        headers: {
          "Content-type": "application/json",
        },
      }
    );

    if (!res.ok) {
      throw new Error(`${res.status} ${res.statusText}`);
    }

    return res.json();
  } catch (error) {
    console.error("Failed to fetch outcome:", error);
  }
}

export {
  serverURL,
  login,
  addRating,
  addInquiry,
  getExchangeRates,
  getTransactions,
  getBranches,
  getMonthlyOutcomeById,
  getMonthlyIncomeById,
  getCategories,
  postTransaction,
};
