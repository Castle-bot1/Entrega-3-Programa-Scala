// --- PUNTO DE ENTRADA ---
object Main extends App {

  // Función pura: filtra figuras con área mínima
  def filtrarGrandes(figuras: List[Figura], minArea: Double): List[Figura] = {
    figuras.filter(f => f.area() >= minArea)
  }

  // Creamos una lista de figuras (OOP)
  val figuras: List[Figura] = List(
    new Circulo(5),
    new Rectangulo(4, 6),
    new Triangulo(3, 8),
    new Circulo(2),
    new Rectangulo(10, 10)
  )

  // --- Control de flujo: bucle con for ---
  println("=== Todas las figuras ===")
  for (figura <- figuras) {
    println(figura.describir())
  }

  // --- Estilo funcional: map para obtener solo las áreas ---
  val areas: List[Double] = figuras.map(f => f.area())
  println(s"\n=== Áreas calculadas con map ===")
  println(areas.map(a => f"$a%.2f").mkString(", "))

  // --- Filtrado funcional ---
  val grandes = filtrarGrandes(figuras, 50.0)
  println(s"\n=== Figuras con área >= 50 ===")
  if (grandes.isEmpty) {
    println("Ninguna figura cumple el criterio.")
  } else {
    grandes.foreach(f => println(f.describir()))
  }

  // --- Control de flujo: match (pattern matching) ---
  println("\n=== Clasificación por tamaño (match) ===")
  for (figura <- figuras) {
    val clasificacion = figura.area() match {
      case a if a < 30  => "pequeña"
      case a if a < 80  => "mediana"
      case _            => "grande"
    }
    println(s"${figura.describir()} => Es $clasificacion")
  }
}