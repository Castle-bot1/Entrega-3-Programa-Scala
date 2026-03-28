// Subclase Triangulo
class Triangulo(base: Double, altura: Double) extends Figura("Triángulo") {
  def area(): Double = (base * altura) / 2
}