// Subclase Circulo
class Circulo(radio: Double) extends Figura("Círculo") {
  def area(): Double = Math.PI * radio * radio
}