class Mascota {

  private String nombre;
  private String especie;
  private boolean atendida;

  public Mascota(String nombre, String especie) {  //constructor
    this.nombre = nombre;
    this.especie = especie;
    this.atendida = false;
  }

  public String getNombre() {
    return nombre;
  }

  public boolean isAtendida() {
    return atendida;
  }

  public void recibirTratamiento() {
    atendida = true;
    System.out.println(nombre + " está feliz después de recibir tratamiento!");
  }
}

class ClinicaVeterinaria {

  private String nombreClinica;
  private Mascota[] pacientes;
  private int cantidadPacientes;

  public ClinicaVeterinaria(String nombreClinica, int capacidadMaxima) { //constructor
    this.nombreClinica = nombreClinica;
    this.pacientes = new Mascota[capacidadMaxima];
    this.cantidadPacientes = 0;
  }

  public void registrarPaciente(Mascota mascota) {

    if (cantidadPacientes < pacientes.length) {

      pacientes[cantidadPacientes] = mascota;
      cantidadPacientes++;

      System.out.println("Mascota " + mascota.getNombre() + " registrada correctamente en la clínica.");

    } else {
      System.out.println("Error: la clínica está llena, no se pueden registrar más pacientes.");
    }
  }

  public void realizarRondaMedica() {
    int i;
    for (i = 0; i < cantidadPacientes; i++) {

      Mascota mascotaActual = pacientes[i];

      if (!mascotaActual.isAtendida()) {
        mascotaActual.recibirTratamiento();
      } else {
        System.out.println(mascotaActual.getNombre() + " ya fue atendida anteriormente.");
      }
    }
  }
}

public class Main {

  public static void main(String[] args) {

    ClinicaVeterinaria clinica = new ClinicaVeterinaria("Veterinaria Patitas", 3);

    Mascota mascota1 = new Mascota("Firulais", "Perro");
    Mascota mascota2 = new Mascota("Michi", "Gato");

    clinica.registrarPaciente(mascota1);
    clinica.registrarPaciente(mascota2);

    System.out.println("\n--- Iniciando ronda médica ---");

    clinica.realizarRondaMedica();
  }
}