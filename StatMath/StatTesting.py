import pandas as pd

def main(filePath : str):
    df = pd.read_csv(filePath)
    return df