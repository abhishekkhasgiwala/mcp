# MCP-Based AI Case Intelligence for Activiti BPM

An **MCP (Model Context Protocol) server** built with **Java** and **Spring Boot** that exposes **Activiti BPM case and transaction data** as AI-consumable tools.  
It enables **IDE-integrated, natural language case analysis** for developers using **IntelliJ IDEA**.

---

##  Overview

Enterprise Activiti BPM systems store rich case data across multiple runtime and history tables.  
Investigating cases typically requires deep schema knowledge and manual SQL queries.

This project provides:
- A **Java-based MCP server**
- **Structured, read-only tools** over Activiti BPM data
- **IDE-first workflows** for faster case investigation

---

## 🧩 Key Features

- ✅ MCP server implemented in **Java**
- ✅ Spring Boot–based tool execution
- ✅ PostgreSQL-backed Activiti BPM schema
- ✅ IntelliJ-friendly MCP client usage
- ✅ Extensible design for AI agents & LLM reasoning

---

## 🏗️ Architecture

┌──────────────────┐
│ IntelliJ IDEA    │
│ (MCP Client)     │
└────────┬─────────┘
    HTTP / MCP
┌────────▼─────────┐
│ MCP Server       │
│ Spring Boot      │
│ Java 17          │
│ Tool Registry    │
└────────┬─────────┘
  JDBC (Read-Only)
┌────────▼─────────┐
│ PostgreSQL       │
│ Activiti BPM DB  │
│ ACT_RU_*         │
│ ACT_HI_*         │
└──────────────────┘

---