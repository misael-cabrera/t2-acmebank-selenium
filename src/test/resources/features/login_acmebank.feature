Feature: Login en ACME Bank

  Scenario: Navegar a la pagina de login de ACME Bank
    Given Se navega a la pagina "login_acmebank.html"

  Scenario: Escenario 1 - Login exitoso
    Given Se navega a la pagina "login_acmebank.html"
    When Se ingresa el usuario "admin" y la contrasena "12345"
    And Se hace clic en el boton de login
    Then Se debe mostrar el mensaje "Bienvenido, admin"

  Scenario: Escenario 2 - Credenciales invalidas
    Given Se navega a la pagina "login_acmebank.html"
    When Se ingresa el usuario "usuario_incorrecto" y la contrasena "clave_incorrecta"
    And Se hace clic en el boton de login
    Then Se debe mostrar el mensaje "Credenciales inválidas"

  Scenario: Escenario 3 - Campos vacios
    Given Se navega a la pagina "login_acmebank.html"
    When Se hace clic en el boton de login
    Then Se debe mostrar el mensaje "Todos los campos son obligatorios"