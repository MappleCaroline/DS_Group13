# Recipe Search Engine - Backend

## Overview

This backend is built with Java and Spring Boot.
It uses the Tavily API to search for recipes
based on user-provided ingredients.

## Implemented Features

- Tavily API integration
- Webpage keyword scoring
- Webpage ranking
- Website ranking
- Original order vs re-ranked results
- Related keyword recommendation

## Data Structures

- ArrayList: stores search results
- HashSet: prevents duplicate keyword scoring
- HashMap: groups websites and counts keywords
- PriorityQueue: ranks websites by total score

## Requirements

- Java 21
- Tavily API key
- Internet connection

## How to Run

Open the Backend folder in VS Code.

Set TAVILY_API_KEY as an environment variable.

For macOS (zsh):

```bash
read -s "TAVILY_API_KEY?Paste your API key: "
export TAVILY_API_KEY
sh mvnw spring-boot:run
```

For Windows (PowerShell):

```powershell
$env:TAVILY_API_KEY = Read-Host "Enter API key" -MaskInput
.\mvnw.cmd spring-boot:run
```

## Search API

Endpoint:

GET /api/recipes

Example:

http://localhost:8080/api/recipes?query=chicken,rice,egg

## Response Fields

- query: user input
- totalPages: number of webpages
- totalWebsites: number of websites
- originalPages: original Tavily results
- rankedPages: re-ranked webpages
- rankedWebsites: ranked websites
- relatedKeywords: suggested keywords

## Frontend Integration

Place the frontend files inside:

src/main/resources/static/

Use JavaScript to request search results:

```javascript
const query = "chicken,rice,egg";

fetch("/api/recipes?query=" + encodeURIComponent(query))
    .then(response => response.json())
    .then(data => console.log(data));
```

## Security

Do not upload API keys to GitHub.

## Status

Core backend implemented and tested locally.
Frontend and multilingual integration pending.
