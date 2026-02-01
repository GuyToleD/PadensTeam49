export const fireErrorSwal = (text) => {
  Swal.fire({
    title: "שגיאה",
    text,
    icon: "error",
    confirmButtonText: "סגור",
  });
};