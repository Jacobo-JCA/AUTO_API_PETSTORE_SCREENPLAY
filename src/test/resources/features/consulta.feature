Feature: Gestión de usuarios en la API de PetStore

  Scenario: Ciclo de vida completo de un usuario (CRUD)
    Given que el actor desea gestionar usuarios en la API
    When el intenta crear un usuario con los siguientes datos
      | id | username | firstName | lastName | email | password | phone | userStatus |
      | 10 | jdoe     | John      | Doe      | j@d.com| 12345    | 555   | 1          |
    Then el deberia ver el codigo de estado 200
    When el consulta el usuario con el nombre "jdoe"
    Then el deberia ver que el nombre es "John"
    When el actualiza el nombre del usuario "jdoe" a "Johnny"
    Then el deberia ver el codigo de estado 200
    When el elimina el usuario con el nombre "jdoe"
    Then el deberia ver el codigo de estado 200
