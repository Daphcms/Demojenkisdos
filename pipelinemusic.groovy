pipeline {
    agent any

    parameters {
        string(name: 'NOMBRE', defaultValue: 'Sara', description: 'Ingresa tu nombre')
        string(name: 'GENERO', defaultValue: 'Rock', description: 'Ingresa tu género musical favorito')
        string(name: 'CANCION', defaultValue: 'Bohemian Rhapsody', description: 'Ingresa una canción que te guste')
    }

    stages {
        stage('Clonar Repositorio') {
            steps {
                git branch: 'main', url: 'https://github.com/Daphcms/Demojenkisdos.git'
            }
        }

        stage('Compilar Java') {
            steps {
                script {
                    bat "javac Musica.java"
                }
            }
        }

        stage('Ejecutar Programa con Parámetros') {
            steps {
                script {
                    bat "java Musica \"${params.NOMBRE}\" \"${params.GENERO}\" \"${params.CANCION}\""
                }
            }
        }
    }
}
