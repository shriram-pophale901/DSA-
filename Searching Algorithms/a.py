from pyspark.sql import SparkSession
from pyspark.sql.functions import col, avg, count

# Initialize Spark Session
spark = SparkSession.builder.appName("MovieRatingsAnalysis").getOrCreate()

# Load Data (Assuming CSV format)
movies_df = spark.read.csv("movies.csv", header=True, inferSchema=True)
ratings_df = spark.read.csv("ratings.csv", header=True, inferSchema=True)

# Display Schema
movies_df.printSchema()
ratings_df.printSchema()

# Data Cleaning: Removing Null Values
movies_df = movies_df.dropna()
ratings_df = ratings_df.dropna()

# Joining Movie and Ratings Data
movie_ratings_df = ratings_df.join(movies_df, on="movieId", how="inner")

# Calculate Average Rating Per Movie
avg_ratings_df = movie_ratings_df.groupBy("title").agg(avg("rating").alias("average_rating"), count("rating").alias("rating_count"))

# Filter Movies with More Than 50 Ratings for Reliability
popular_movies_df = avg_ratings_df.filter(col("rating_count") > 50)

# Sort by Highest Average Rating
top_movies_df = popular_movies_df.orderBy(col("average_rating").desc())

# Show Top 10 Movies
top_movies_df.show(10)

# Save Results to CSV
top_movies_df.coalesce(1).write.csv("top_movies.csv", header=True, mode="overwrite")

# Stop Spark Session
spark.stop()
