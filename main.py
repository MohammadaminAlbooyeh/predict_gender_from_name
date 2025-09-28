import numpy as np
import pandas as pd
import json
from faker import Faker
from names_dataset import NameDataset


nd = NameDataset()

en_faker = Faker('en')
fa_faker = Faker('fa')

# en_faker.name()
# fa_faker.name()

# nd.search_first_name('John')


def make_name(n=100):
    """Generate a random name.

    Args:
        n (int, optional): The number of names to generate. Defaults to 100.

    Returns:
        _type_: _description_
    """
    if np.random.rand() > 0.5:
        return en_faker.name()
    else:
        return fa_faker.name()


df = pd.DataFrame({
    'full_name': [make_name() for _ in range(100)]
})

df['First Name'] = df['full_name'].apply(lambda full_name: full_name.split()[0])
df['Last Name'] = df['full_name'].apply(lambda full_name: ' '.join(full_name.split()[1:]) if len(full_name.split()) > 1 else '')
df.to_csv('./names.csv', index=False)


def name_to_gender(first_name):
    """Convert a name to its predicted gender.

    Args:
        first_name (str): The first name to predict the gender for.

    Returns:
        str: The predicted gender ("male", "female", or "unknown").
    """
    # Use the NameDataset to predict gender
    result = nd.search(first_name)
    if result:
        return max(result['gender'], key=result['gender'].get)
    return "unknown"

name_to_gender('John')
