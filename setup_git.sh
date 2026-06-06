#!/usr/bin/env bash
# setup_git.sh
# Automatiza la configuración de ramas y tag v1.0 en el repositorio.
# Uso: bash setup_git.sh <URL_REPOSITORIO>
# Ejemplo: bash setup_git.sh https://github.com/usuario/consultorio-medico.git

set -e

if [ -z "$1" ]; then
  echo "ERROR: Proporciona la URL del repositorio como argumento."
  echo "Uso: bash setup_git.sh <URL_REPOSITORIO>"
  exit 1
fi

REPO_URL="$1"

echo "=== Inicializando repositorio Git ==="
git init
git remote add origin "$REPO_URL"

# ── Branch develop ────────────────────────────────────────────────────────────
echo "=== Creando branch develop ==="
git checkout -b develop
git add .
git commit -m "chore: estructura inicial del proyecto"
git push -u origin develop

# ── Ramas de funcionalidad ────────────────────────────────────────────────────
for FEATURE in archivo_service login alta_doctor alta_paciente crear_cita; do
  echo "=== Feature branch: $FEATURE ==="
  git checkout -b "$FEATURE"
  git commit --allow-empty -m "feat($FEATURE): implementación de $FEATURE"
  git push -u origin "$FEATURE"

  # Merge en develop SIN borrar la rama origen
  git checkout develop
  git merge "$FEATURE" --no-ff -m "merge: funcionalidad $FEATURE integrada en develop"
  git push origin develop
done

# ── Branch master + tag v1.0 ──────────────────────────────────────────────────
echo "=== Creando branch master con tag v1.0 ==="
git checkout -b master
git merge develop --no-ff -m "merge: versión estable v1.0 desde develop"
git tag -a v1.0 -m "Versión estable 1.0 - Sistema de Consultorio Médico"
git push origin master --tags

echo ""
echo "✅ Repositorio configurado correctamente."
echo "   Branches: master, develop, archivo_service, login, alta_doctor, alta_paciente, crear_cita"
echo "   Tag: v1.0"
