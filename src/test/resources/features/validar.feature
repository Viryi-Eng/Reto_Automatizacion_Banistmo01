# language: es
# encoding: UTF-8

Característica: Ingresar a la pagina banistmo y navega a la seccion aprender es facil

  Como usuario de la pagina banistmo
  Quiero ingresar a la plataforma
  Para validar descarga de archivos pdf

  @RegistoUtest
  @UserHistory=mitest456

  Escenario: Validar la seccion Aprender es facil

    Dado que el usuario ingresa a banistmo
    Cuando selecciona la opcion Aprender es facil
    Entonces debe visualizar la seccion descubre mas y descargar archivo pdf