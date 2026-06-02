// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    // Plugin de Firebase declarado aquí ("apply false") y aplicado de verdad en el módulo app
    alias(libs.plugins.google.services) apply false
}