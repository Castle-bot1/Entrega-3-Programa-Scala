// Subclase Rectangulo
class Rectangulo(base: Double, altura: Double) extends Figura("Rectángulo") {
  def area(): Double = base * altura
}