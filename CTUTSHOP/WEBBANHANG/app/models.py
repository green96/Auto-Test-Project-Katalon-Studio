from django.db import models
from django.contrib.auth.models import User
# Create your models here.


class Categogy(models.Model):
    sub_category = models.ForeignKey("self", on_delete=models.CASCADE, related_name='sub_categoríes', null=True,
                                     blank=True)
    is_sub = models.BooleanField(default=False)
    name = models.CharField(max_length=200, null=True)
    slug = models.SlugField(max_length=200, unique=True)

    def __str__(self):
        return self.name


class Product(models.Model):
    category = models.ManyToManyField(Categogy, related_name='product')
    name = models.CharField(max_length=200, null=True)
    price = models.FloatField()
    image = models.ImageField(null=True, blank=True)
    detail = models.TextField(null=True, blank=True)


    def __str__(self):
        return self.name

    @property
    def ImageURL(self):
        try:
            url = self.image.url
        except:
            url = ''
        return url