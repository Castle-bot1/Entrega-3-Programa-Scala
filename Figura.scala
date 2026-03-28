// Clase base abstracta
abstract class Figura(nombre: String) {
  def area(): Double
  def describir(): String = s"$nombre con área = ${area()}"
}