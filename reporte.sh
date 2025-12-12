#!/bin/bash

echo "📊 Generando reporte HTML..."
mvn verify -DskipTests

if [ $? -eq 0 ]; then
    echo ""
    echo "✅ Reporte generado exitosamente!"
    echo ""
    echo "📂 Ubicación del reporte:"
    echo "   target/cucumber-reports/cucumber-html-reports/overview-features.html"
    echo ""
    echo "🌐 Para abrirlo en el navegador:"
    echo "   xdg-open target/cucumber-reports/cucumber-html-reports/overview-features.html"
    echo ""
else
    echo ""
    echo "❌ Error al generar el reporte"
    echo "   Asegúrate de haber ejecutado primero el CucumberRunner desde IntelliJ"
    echo ""
fi

