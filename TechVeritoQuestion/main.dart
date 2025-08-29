import 'package:flutter/material.dart';

void main() {
  runApp(MyApp()); // Corrected method name
}

class MyApp extends StatelessWidget { // Corrected class name to match usage
  const MyApp({super.key}); // Corrected constructor name

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      home: Scaffold(
        appBar: AppBar(
          title: const Text("First App"),
          backgroundColor: Colors.blue,
          centerTitle: true,
        ),
        body: Center(
          child: Column(
            mainAxisAlignment: MainAxisAlignment.center,
            children: [
              Text("Company: Core2web", style: TextStyle(fontSize: 30)),
              SizedBox(height: 20),
              Text("Teacher: Shashi", style: TextStyle(fontSize: 30)),
              SizedBox(height: 20),
              Row(
                mainAxisAlignment: MainAxisAlignment.center,
                children: [
                  Container(height: 100, width: 100, color: Colors.blue),
                  SizedBox(width: 20),
                  Container(height: 100, width: 100, color: Colors.red),
                  SizedBox(width: 20),
                  Container(height: 100, width: 100, color: Colors.red),
                ],
              ),
            ],
          ),
        ),
      ),
    );
  }
}
