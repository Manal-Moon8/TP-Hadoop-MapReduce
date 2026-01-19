# TP Hadoop MapReduce

## Objectif
Mise en place d’un cluster Hadoop (3 nœuds) via Docker, manipulation HDFS et exécution de jobs MapReduce.

## Environnement
- Hadoop 3.x
- Docker (1 master + 2 workers)
- Java 8
- Maven

## Jobs réalisés
### 1) WordCount
- Input : fichier texte
- Output : nombre d’occurrences des mots
- Résultats stockés dans HDFS

### 2) TotalSalesByStore
- Input : purchases.txt
- Output : total des ventes par ville (store)
- Résultats : `/user/root/out`

## Exécution
```bash
hadoop jar wordcount-1.0-SNAPSHOT-jar-with-dependencies.jar \
/user/root/input/purchases.txt /user/root/out

 
