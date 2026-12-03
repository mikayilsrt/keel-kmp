## 📝 Résumé

<!-- Que fait cette PR ? 2-3 phrases max. Le "pourquoi" plus que le "comment". -->

---

## 🎬 Démo

> Screenshot ou vidéo **obligatoire** pour tout changement visuel (UI, animation, layout), sur Android **et** iOS.
Utiliser la balise HTML ci-dessous plutôt qu'un simple glisser-déposer d'image, pour limiter la largeur d'affichage.

```html
<img src="LIEN_DE_L_IMAGE" width="300" />
```

| Android | iOS |
| --- | --- |
| <img src="LIEN_ANDROID" width="300" /> | <img src="LIEN_IOS" width="300" /> |

---

## 🧪 Comment tester

<!-- Étapes pour qu'un reviewer puisse vérifier manuellement le comportement. -->

1. 
2. 
3. 

---

## ✅ Checklist avant de demander la review

- [ ] Branche à jour avec la branche cible (rebase/merge fait)
- [ ] CI verte (jobs `Android`, `iOS` et `Quality` du workflow Check)
- [ ] Tests ajoutés/mis à jour si nécessaire (`./gradlew allTests`)
- [ ] `./gradlew staticAnalysis` vert (formatage corrigé avec `./gradlew ktlintFormat`)
- [ ] Règles de dépendances respectées (un `impl` ne dépend que d'`api`, `core` ne dépend pas de `feature`)
- [ ] Schéma Room commité et migration ajoutée si la base a changé
- [ ] Pas de code commenté / TODO oublié / log de debug

---

## ⚠️ Points d'attention pour le reviewer

<!-- Zones sensibles, choix techniques discutables, dépendances avec d'autres PR en cours. -->

---

## 💬 Notes complémentaires

<!-- Impact sur d'autres modules, migration nécessaire, follow-up prévu, etc. -->
