from django.shortcuts import render
from django.http import HttpResponse
from .models import *
# Create your views here.

def home(request):
    products = Product.objects.all()
    categories = Categogy.objects.filter(is_sub=False)
    context = {'categories': categories, 'products': products}
    return render(request, 'app/home.html', context)


def search(request):
    if request.method == "POST":
        searched = request.POST["searched"]
        keys = Product.objects.filter(name__contains=searched)
    categories = Categogy.objects.filter(is_sub=False)
    return render(request, 'app/search.html', {'categories': categories, "searched": searched, "keys": keys})


def detail(request):
    id = request.GET.get('id', '')
    products = Product.objects.filter(id=id)
    categories = Categogy.objects.filter(is_sub=False)
    context = {'categories': categories, 'products': products}
    return render(request, 'app/detail.html', context)


def category(request):
    categories = Categogy.objects.filter(is_sub=False)
    active_categogy = request.GET.get('category', '')
    if active_categogy:
        products = Product.objects.filter(category__slug = active_categogy)
    context ={'categories': categories, 'products': products, 'active_categogy':active_categogy}
    return render(request, 'app/category.html', context)


def about(request):
    categories = Categogy.objects.filter(is_sub=False)
    context = {'categories': categories}
    return render(request, 'app/about.html', context)