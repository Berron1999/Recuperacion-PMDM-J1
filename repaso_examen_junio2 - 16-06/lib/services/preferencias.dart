// Clase singleton que gestiona las preferencias del usuario
// usando SharedPreferences para persistir los datos entre sesiones
import 'package:shared_preferences/shared_preferences.dart';

class Preferencias {
  // Instancia única del singleton (patrón Singleton)
  static final Preferencias _instancia = Preferencias._internal();

  factory Preferencias() => _instancia;

  Preferencias._internal();

  // Referencia a SharedPreferences, se inicializa una sola vez
  late SharedPreferences _prefs;

  // Método que inicializa SharedPreferences
  // Debe llamarse antes de usar cualquier getter/setter
  Future<void> init() async {
    _prefs = await SharedPreferences.getInstance();
  }

  // --- NOMBRE ---
  // Getter para obtener el nombre guardado (devuelve '' si no existe)
  String get nombre => _prefs.getString('nombre') ?? '';

  // Setter para guardar el nombre en SharedPreferences
  set nombre(String value) => _prefs.setString('nombre', value);

  // --- EDAD ---
  // Getter para obtener la edad guardada (devuelve 0 si no existe)
  int get edad => _prefs.getInt('edad') ?? 0;

  // Setter para guardar la edad
  set edad(int value) => _prefs.setInt('edad', value);

  // --- DEPORTES FAVORITOS ---
  // Getter para obtener la lista de deportes guardada
  List<String> get deportesFavoritos =>
      _prefs.getStringList('deportes') ?? [];

  // Setter para guardar la lista de deportes
  set deportesFavoritos(List<String> value) =>
      _prefs.setStringList('deportes', value);
}