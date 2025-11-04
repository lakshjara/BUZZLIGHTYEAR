function cambiar(imagen, fondo) {
  document.getElementById('buzz').src = imagen;
  document.body.style.backgroundImage = "url('" + fondo + "')";
}
