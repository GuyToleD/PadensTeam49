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
  return await (await getData(`${serverURL}/transactions/${accountId}`)).json();
};

const getMonthlyIncomeById = async (accountId) => {
  try {
    const res = await fetch(`${serverURL}/transactions/${accountId}/income`);

    if (!res.ok) {
      throw new Error(`${res.status} ${res.statusText}`);
    }

    return res.json();
  } catch (error) {
    console.error("Failed to fetch outcome:", error);
  }
};

const getMonthlyOutcomeById = async (accountId) => {
  try {
    const res = await fetch(`${serverURL}/transactions/${accountId}/outcome`);

    if (!res.ok) {
      throw new Error(`${res.status} ${res.statusText}`);
    }

    return res.json();
  } catch (error) {
    console.error("Failed to fetch outcome:", error);
  }
};

const getBranches = async () => {
  return await (await getData(`${serverURL}/branches`)).json();
};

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
};
