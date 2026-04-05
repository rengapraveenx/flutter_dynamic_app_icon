import 'package:flutter/material.dart';
import 'package:flutter/services.dart';

void main() {
  runApp(const MyApp());
}

/// 🔌 Method Channel
class AppIconChanger {
  static const platform = MethodChannel('app.icon.change');

  static Future<void> changeIcon(String icon) async {
    try {
      await platform.invokeMethod('changeIcon', {"icon": icon});
    } catch (e) {
      debugPrint("Error changing icon: $e");
    }
  }
}

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'Dynamic Icon Demo',
      theme: ThemeData(
        colorScheme: ColorScheme.fromSeed(seedColor: Colors.deepPurple),
      ),
      home: const MyHomePage(title: 'Dynamic App Icon'),
    );
  }
}

class MyHomePage extends StatefulWidget {
  const MyHomePage({super.key, required this.title});
  final String title;

  @override
  State<MyHomePage> createState() => _MyHomePageState();
}

class _MyHomePageState extends State<MyHomePage> {
  void _setDefaultIcon() {
    AppIconChanger.changeIcon("default");
  }

  void _setAltIcon() {
    AppIconChanger.changeIcon("alt");
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: Text(widget.title),
        backgroundColor: Theme.of(context).colorScheme.inversePrimary,
      ),
      body: Center(
        child: Column(
          mainAxisAlignment: MainAxisAlignment.center,
          children: [
            const Text(
              "Change App Icon",
              style: TextStyle(fontSize: 20, fontWeight: FontWeight.bold),
            ),

            const SizedBox(height: 30),

            ElevatedButton(
              onPressed: _setDefaultIcon,
              child: const Text("Default Icon"),
            ),

            const SizedBox(height: 20),

            ElevatedButton(
              onPressed: _setAltIcon,
              child: const Text("Alternate Icon"),
            ),
          ],
        ),
      ),
    );
  }
}
