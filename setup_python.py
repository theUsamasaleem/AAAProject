#!/usr/bin/env python3
"""
Python Environment Setup Script for AAAProject
This script helps set up the Python environment and dependencies
"""

import subprocess
import sys
import os

def check_python_version():
    """Check if Python version is compatible"""
    version = sys.version_info
    print(f"Python version: {version.major}.{version.minor}.{version.micro}")

    if version.major < 3 or (version.major == 3 and version.minor < 8):
        print("❌ Python 3.8 or higher is required!")
        return False
    else:
        print("✅ Python version is compatible")
        return True

def install_dependencies():
    """Install required Python packages"""
    print("\n📦 Installing Python dependencies...")

    packages = [
        "matplotlib>=3.8.0",
        "pandas>=2.1.0",
        "numpy>=1.25.0",
        "seaborn>=0.13.0"
    ]

    for package in packages:
        try:
            print(f"Installing {package}...")
            subprocess.check_call([sys.executable, "-m", "pip", "install", package])
            print(f"✅ {package} installed successfully")
        except subprocess.CalledProcessError as e:
            print(f"❌ Failed to install {package}: {e}")
            return False

    return True

def test_imports():
    """Test if all required packages can be imported"""
    print("\n🧪 Testing package imports...")

    packages = {
        "matplotlib": "matplotlib.pyplot",
        "pandas": "pandas",
        "numpy": "numpy",
        "seaborn": "seaborn"
    }

    for name, module in packages.items():
        try:
            __import__(module)
            print(f"✅ {name} import successful")
        except ImportError as e:
            print(f"❌ {name} import failed: {e}")
            return False

    return True

def setup_project():
    """Main setup function"""
    print("🚀 AAAProject Python Environment Setup")
    print("=" * 50)

    # Check Python version
    if not check_python_version():
        sys.exit(1)

    # Install dependencies
    if not install_dependencies():
        print("❌ Dependency installation failed!")
        sys.exit(1)

    # Test imports
    if not test_imports():
        print("❌ Package import testing failed!")
        sys.exit(1)

    print("\n🎉 Python environment setup completed successfully!")
    print("\nYou can now run the visualization scripts:")
    print("  python scripts/create_comprehensive_visualizations.py")
    print("  python scripts/simple_graph_visual.py")
    print("\nIn IntelliJ IDEA:")
    print("  1. Go to File → Project Structure")
    print("  2. Under SDKs, add Python 3.13")
    print("  3. Set the project SDK to Python 3.13")
    print("  4. Mark 'scripts' folder as Sources Root")

if __name__ == "__main__":
    setup_project()
