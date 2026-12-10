// El navegador pide /api/saludo y muestra el JSON sin recargar la página.
document.getElementById("pedir").addEventListener("click", async () => {
  const respuesta = await fetch("/api/saludo");
  const datos = await respuesta.json();
  document.getElementById("resultado").textContent = JSON.stringify(datos, null, 2);
});
