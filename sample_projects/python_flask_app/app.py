#!/usr/bin/env python3
"""
Sample Python Flask Application

A minimal Flask web application for testing the CI Pipeline Generation Agent.
This application demonstrates a typical Python web service structure.
"""

from flask import Flask, jsonify, request
import os
import logging

# Configure logging
logging.basicConfig(level=logging.INFO)
logger = logging.getLogger(__name__)

# Create Flask application instance
app = Flask(__name__)

# Configuration
app.config['ENV'] = os.getenv('FLASK_ENV', 'production')
app.config['DEBUG'] = os.getenv('FLASK_DEBUG', 'False').lower() == 'true'


@app.route('/')
def home():
    """Home endpoint that returns basic application information."""
    return jsonify({
        "message": "Welcome to the Sample Flask Application!",
        "version": "1.0.0",
        "status": "running",
        "environment": app.config['ENV']
    })


@app.route('/health')
def health_check():
    """Health check endpoint for monitoring and load balancers."""
    return jsonify({
        "status": "healthy",
        "timestamp": "2025-09-21T00:00:00Z",
        "version": "1.0.0"
    }), 200


@app.route('/api/users', methods=['GET'])
def get_users():
    """Sample API endpoint that returns mock user data."""
    users = [
        {"id": 1, "name": "Alice Johnson", "email": "alice@example.com", "role": "developer"},
        {"id": 2, "name": "Bob Smith", "email": "bob@example.com", "role": "designer"},
        {"id": 3, "name": "Carol White", "email": "carol@example.com", "role": "manager"}
    ]
    return jsonify({
        "users": users,
        "total": len(users)
    })


@app.route('/api/users', methods=['POST'])
def create_user():
    """Sample API endpoint for creating a new user."""
    user_data = request.get_json()
    
    if not user_data or 'name' not in user_data or 'email' not in user_data:
        return jsonify({
            "error": "Invalid request. Name and email are required."
        }), 400
    
    # In a real application, you would save this to a database
    new_user = {
        "id": 999,  # Mock ID
        "name": user_data['name'],
        "email": user_data['email'],
        "role": user_data.get('role', 'user')
    }
    
    logger.info(f"Created new user: {new_user['name']} ({new_user['email']})")
    
    return jsonify({
        "message": "User created successfully",
        "user": new_user
    }), 201


@app.route('/api/stats')
def get_stats():
    """Sample endpoint that returns application statistics."""
    return jsonify({
        "requests_served": 12345,
        "uptime_hours": 72,
        "active_users": 156,
        "database_connections": 5,
        "memory_usage_mb": 245
    })


@app.errorhandler(404)
def not_found(error):
    """Handle 404 errors with a JSON response."""
    return jsonify({
        "error": "Resource not found",
        "status_code": 404
    }), 404


@app.errorhandler(500)
def internal_error(error):
    """Handle 500 errors with a JSON response."""
    logger.error(f"Internal server error: {error}")
    return jsonify({
        "error": "Internal server error",
        "status_code": 500
    }), 500


if __name__ == '__main__':
    # Get configuration from environment variables
    host = os.getenv('FLASK_HOST', '0.0.0.0')
    port = int(os.getenv('FLASK_PORT', 5000))
    debug = os.getenv('FLASK_DEBUG', 'False').lower() == 'true'
    
    logger.info(f"Starting Flask application on {host}:{port}")
    logger.info(f"Debug mode: {debug}")
    logger.info(f"Environment: {app.config['ENV']}")
    
    # Run the application
    app.run(host=host, port=port, debug=debug)